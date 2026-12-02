package br.com.restaurante.rest;

import java.sql.SQLException;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import br.com.restaurante.modelo.Prato;
import br.com.restaurante.servico.PratoServico;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/cardapio")
@Tag(name = "Cardápio", description = "Operações REST de gestão do cardápio do restaurante")
public class CardapioRestController {

    private final PratoServico pratoServico = new PratoServico();

    @GetMapping
    @Operation(summary = "Listar todos os pratos")
    public ResponseEntity<List<Prato>> listarTodos() throws SQLException {
        return ResponseEntity.ok(pratoServico.listarCardapio());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar prato por ID")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(pratoServico.buscarPorId(id));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (SQLException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    @PostMapping
    @Operation(summary = "Cadastrar novo prato")
    public ResponseEntity<?> cadastrar(@RequestBody Prato prato) {
        try {
            Prato salvo = pratoServico.cadastrarPrato(prato);
            return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (SQLException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar prato existente")
    public ResponseEntity<?> atualizar(@PathVariable Long id, @RequestBody Prato prato) {
        try {
            prato.setId(id);
            Prato atualizado = pratoServico.atualizarPrato(prato);
            return ResponseEntity.ok(atualizado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (SQLException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remover prato do cardápio")
    public ResponseEntity<?> remover(@PathVariable Long id) {
        try {
            pratoServico.removerPrato(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (SQLException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
}