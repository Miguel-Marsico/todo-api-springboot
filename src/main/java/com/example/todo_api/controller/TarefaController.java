package com.example.todo_api.controller;

import com.example.todo_api.dto.TarefaRequestDTO;
import com.example.todo_api.dto.TarefaResponseDTO;
import com.example.todo_api.model.Usuario;
import com.example.todo_api.service.TarefaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tarefas")
@RequiredArgsConstructor
@Tag(name = "Tarefas", description = "Endpoints para gerenciamento de tarefas")
@SecurityRequirement(name = "bearerAuth")
public class TarefaController {

    private final TarefaService tarefaService;

    @PostMapping
    @Operation(summary = "Criar nova tarefa", description = "Cria uma nova tarefa para o usuário autenticado")
    public ResponseEntity<TarefaResponseDTO> criarTarefa(
            @Valid @RequestBody TarefaRequestDTO requestDTO,
            @AuthenticationPrincipal Usuario usuario) {
        TarefaResponseDTO tarefaCriada = tarefaService.criarTarefa(requestDTO, usuario.getId());
        return new ResponseEntity<>(tarefaCriada, HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Listar todas as tarefas", description = "Retorna todas as tarefas do usuário autenticado")
    public ResponseEntity<List<TarefaResponseDTO>> listarTarefas(
            @AuthenticationPrincipal Usuario usuario) {
        List<TarefaResponseDTO> tarefas = tarefaService.listarTarefasDoUsuario(usuario.getId());
        return ResponseEntity.ok(tarefas);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar tarefa por ID", description = "Retorna uma tarefa específica do usuário autenticado")
    public ResponseEntity<TarefaResponseDTO> buscarTarefaPorId(
            @PathVariable Long id,
            @AuthenticationPrincipal Usuario usuario) {
        TarefaResponseDTO tarefa = tarefaService.buscarTarefaPorId(id, usuario.getId());
        return ResponseEntity.ok(tarefa);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar tarefa", description = "Atualiza uma tarefa existente do usuário autenticado")
    public ResponseEntity<TarefaResponseDTO> atualizarTarefa(
            @PathVariable Long id,
            @Valid @RequestBody TarefaRequestDTO requestDTO,
            @AuthenticationPrincipal Usuario usuario) {
        TarefaResponseDTO tarefaAtualizada = tarefaService.atualizarTarefa(id, requestDTO, usuario.getId());
        return ResponseEntity.ok(tarefaAtualizada);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar tarefa", description = "Remove uma tarefa do usuário autenticado")
    public ResponseEntity<Void> deletarTarefa(
            @PathVariable Long id,
            @AuthenticationPrincipal Usuario usuario) {
        tarefaService.deletarTarefa(id, usuario.getId());
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/concluir")
    @Operation(summary = "Marcar tarefa como concluída", description = "Marca uma tarefa como concluída")
    public ResponseEntity<TarefaResponseDTO> marcarComoConcluida(
            @PathVariable Long id,
            @AuthenticationPrincipal Usuario usuario) {
        TarefaResponseDTO tarefa = tarefaService.marcarComoConcluida(id, usuario.getId());
        return ResponseEntity.ok(tarefa);
    }
}
