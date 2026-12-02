package br.com.restaurante.soap;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import br.com.restaurante.modelo.Prato;
import br.com.restaurante.servico.PratoServico;

@WebService(serviceName = "CardapioService")
public class CardapioWebService {

    private final PratoServico pratoServico = new PratoServico();

    @WebMethod(operationName = "listarCardapio")
    public List<Prato> listarCardapio() throws SQLException {
        return pratoServico.listarCardapio();
    }

    @WebMethod(operationName = "buscarPratoPorId")
    public Prato buscarPratoPorId(@WebParam(name = "id") Long id) throws SQLException {
        return pratoServico.buscarPorId(id);
    }

    @WebMethod(operationName = "cadastrarPrato")
    public Prato cadastrarPrato(
            @WebParam(name = "nome") String nome,
            @WebParam(name = "descricao") String descricao,
            @WebParam(name = "preco") BigDecimal preco) throws SQLException {
        Prato novo = new Prato(null, nome, descricao, preco, true);
        return pratoServico.cadastrarPrato(novo);
    }

    @WebMethod(operationName = "atualizarPrato")
    public Prato atualizarPrato(
            @WebParam(name = "id") Long id,
            @WebParam(name = "nome") String nome,
            @WebParam(name = "descricao") String descricao,
            @WebParam(name = "preco") BigDecimal preco,
            @WebParam(name = "disponivel") Boolean disponivel) throws SQLException {
        Prato prato = new Prato(id, nome, descricao, preco, disponivel);
        return pratoServico.atualizarPrato(prato);
    }

    @WebMethod(operationName = "removerPrato")
    public boolean removerPrato(@WebParam(name = "id") Long id) throws SQLException {
        pratoServico.removerPrato(id);
        return true;
    }
}