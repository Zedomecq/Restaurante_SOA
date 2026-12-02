package br.com.restaurante.servico;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import br.com.restaurante.modelo.Prato;

@TestMethodOrder(OrderAnnotation.class)
public class PratoServicoTest {

    private static PratoServico servico;
    private static Long idPratoTeste;

    @BeforeAll
    static void inicializar() {
        // Garante que os testes utilizem o banco de laboratorio
        System.setProperty("restaurante.db.name", "restaurante_soap");
        servico = new PratoServico();
    }

    @Test
    @Order(1)
    void deveLancarExcecaoAoCadastrarPratoSemNome() {
        Prato pratoInvalido = new Prato(null, "   ", "Descricao qualquer", new BigDecimal("25.00"), true);

        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> {
            servico.cadastrarPrato(pratoInvalido);
        });

        assertEquals("O nome do prato e obrigatorio.", excecao.getMessage());
    }

    @Test
    @Order(2)
    void deveLancarExcecaoAoCadastrarPratoComPrecoZeroOuNegativo() {
        Prato pratoPrecoZero = new Prato(null, "Suco Natural", "Laranja", BigDecimal.ZERO, true);

        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> {
            servico.cadastrarPrato(pratoPrecoZero);
        });

        assertEquals("O preco do prato deve ser maior que zero.", excecao.getMessage());
    }

    @Test
    @Order(3)
    void deveCadastrarPratoValidoComSucesso() throws SQLException {
        Prato novoPrato = new Prato(null, "Lasanha Bolonhesa JUnit", "Massa artesanal com molho", new BigDecimal("38.90"), null);

        Prato salvo = servico.cadastrarPrato(novoPrato);

        assertNotNull(salvo.getId(), "O ID gerado pelo MySQL nao pode ser nulo");
        assertTrue(salvo.getDisponivel(), "Disponivel deve assumir true por padrao quando nulo");
        idPratoTeste = salvo.getId();
    }

    @Test
    @Order(4)
    void deveBuscarPratoPorIdExistente() throws SQLException {
        assertNotNull(idPratoTeste, "O ID do teste anterior deve existir");

        Prato encontrado = servico.buscarPorId(idPratoTeste);

        assertEquals("Lasanha Bolonhesa JUnit", encontrado.getNome());
        assertEquals(0, new BigDecimal("38.90").compareTo(encontrado.getPreco()));
    }

    @Test
    @Order(5)
    void deveAtualizarPratoExistente() throws SQLException {
        Prato pratoParaAtualizar = servico.buscarPorId(idPratoTeste);
        pratoParaAtualizar.setPreco(new BigDecimal("42.00"));
        pratoParaAtualizar.setDisponivel(false);

        servico.atualizarPrato(pratoParaAtualizar);

        Prato atualizado = servico.buscarPorId(idPratoTeste);
        assertEquals(0, new BigDecimal("42.00").compareTo(atualizado.getPreco()));
        assertFalse(atualizado.getDisponivel());
    }

    @Test
    @Order(6)
    void deveListarCardapioNaoVazio() throws SQLException {
        List<Prato> cardapio = servico.listarCardapio();
        assertFalse(cardapio.isEmpty(), "A lista do cardapio deve conter registros");
    }

    @Test
    @Order(7)
    void deveRemoverPratoEGarantirQueNaoExisteMais() throws SQLException {
        servico.removerPrato(idPratoTeste);

        assertThrows(IllegalArgumentException.class, () -> {
            servico.buscarPorId(idPratoTeste);
        });
    }
}