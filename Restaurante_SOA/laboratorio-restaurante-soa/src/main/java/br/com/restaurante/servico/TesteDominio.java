package br.com.restaurante.servico;

import java.math.BigDecimal;
import br.com.restaurante.modelo.Prato;

public class TesteDominio {
    public static void main(String[] args) {
        try {
            PratoServico servico = new PratoServico();

            Prato novo = new Prato(null, "Feijoada Completa", "Acompanha arroz, couve, farofa e laranja", new BigDecimal("45.90"), true);
            Prato salvo = servico.cadastrarPrato(novo);
            System.out.println("Prato cadastrado com ID: " + salvo.getId());

            System.out.println("\n--- Cardapio Atual ---");
            servico.listarCardapio().forEach(System.out::println);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}