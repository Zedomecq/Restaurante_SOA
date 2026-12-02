package br.com.restaurante.persistencia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import br.com.restaurante.modelo.Prato;

public class PratoDAO {

    public Prato salvar(Prato prato) throws SQLException {
        String sql = "INSERT INTO prato (nome, descricao, preco, disponivel) VALUES (?, ?, ?, ?)";
        try (Connection con = FabricaConexao.obterConexao();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, prato.getNome());
            ps.setString(2, prato.getDescricao());
            ps.setBigDecimal(3, prato.getPreco());
            ps.setBoolean(4, prato.getDisponivel() != null ? prato.getDisponivel() : true);
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    prato.setId(rs.getLong(1));
                }
            }
            return prato;
        }
    }

    public List<Prato> listarTodos() throws SQLException {
        String sql = "SELECT id, nome, descricao, preco, disponivel FROM prato";
        List<Prato> pratos = new ArrayList<>();

        try (Connection con = FabricaConexao.obterConexao();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                pratos.add(mapearPrato(rs));
            }
        }
        return pratos;
    }

    public Optional<Prato> buscarPorId(Long id) throws SQLException {
        String sql = "SELECT id, nome, descricao, preco, disponivel FROM prato WHERE id = ?";
        try (Connection con = FabricaConexao.obterConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapearPrato(rs));
                }
            }
        }
        return Optional.empty();
    }

    public boolean atualizar(Prato prato) throws SQLException {
        String sql = "UPDATE prato SET nome = ?, descricao = ?, preco = ?, disponivel = ? WHERE id = ?";
        try (Connection con = FabricaConexao.obterConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, prato.getNome());
            ps.setString(2, prato.getDescricao());
            ps.setBigDecimal(3, prato.getPreco());
            ps.setBoolean(4, prato.getDisponivel());
            ps.setLong(5, prato.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean remover(Long id) throws SQLException {
        String sql = "DELETE FROM prato WHERE id = ?";
        try (Connection con = FabricaConexao.obterConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private Prato mapearPrato(ResultSet rs) throws SQLException {
        return new Prato(
            rs.getLong("id"),
            rs.getString("nome"),
            rs.getString("descricao"),
            rs.getBigDecimal("preco"),
            rs.getBoolean("disponivel")
        );
    }
}