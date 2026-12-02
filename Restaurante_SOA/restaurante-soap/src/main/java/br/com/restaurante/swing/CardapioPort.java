package br.com.restaurante.swing;

import java.math.BigDecimal;
import java.util.List;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import br.com.restaurante.modelo.Prato;

@WebService(name = "CardapioWebService", targetNamespace = "http://soap.restaurante.com.br/")
public interface CardapioPort {

    @WebMethod
    List<Prato> listarCardapio();

    @WebMethod
    Prato cadastrarPrato(
        @WebParam(name = "nome") String nome,
        @WebParam(name = "descricao") String descricao,
        @WebParam(name = "preco") BigDecimal preco);

    @WebMethod
    boolean removerPrato(@WebParam(name = "id") Long id);
}