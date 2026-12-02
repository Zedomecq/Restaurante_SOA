package br.com.restaurante.servico;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import br.com.restaurante.modelo.Prato;
import br.com.restaurante.persistencia.PratoDAO;

public class PratoServico {

    private final PratoDAO pratoDAO;

    public PratoServico() {
        this.pratoDAO = new PratoDAO();
    }

    public Prato cadastrarPrato(Prato prato) throws SQLException {
        validarPrato(prato);
        if (prato.getDisponivel() == null) {
            prato.setDisponivel(true);
        }
        return pratoDAO.salvar(prato);
    }

    public List<Prato> listarCardapio() throws SQLException {
        return pratoDAO.listarTodos();
    }

    public Prato buscarPorId(Long id) throws SQLException {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("O ID do prato deve ser um numero positivo.");
        }
        return pratoDAO.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Prato nao encontrado para o ID: " + id));
    }

    public Prato atualizarPrato(Prato prato) throws SQLException {
        if (prato.getId() == null || prato.getId() <= 0) {
            throw new IllegalArgumentException("ID obrigatorio para atualizacao do prato.");
        }
        validarPrato(prato);
        buscarPorId(prato.getId()); // Garante que o prato existe antes de atualizar
        pratoDAO.atualizar(prato);
        return prato;
    }

    public void removerPrato(Long id) throws SQLException {
        buscarPorId(id); // Garante que existe
        pratoDAO.remover(id);
    }

    private void validarPrato(Prato prato) {
        if (prato == null) {
            throw new IllegalArgumentException("Os dados do prato nao podem ser nulos.");
        }
        if (prato.getNome() == null || prato.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do prato e obrigatorio.");
        }
        if (prato.getPreco() == null || prato.getPreco().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O preco do prato deve ser maior que zero.");
        }
    }
}