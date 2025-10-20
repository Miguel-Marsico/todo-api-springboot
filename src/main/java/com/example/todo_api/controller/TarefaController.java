package com.example.todo_api.controller;

import com.example.todo_api.dto.TarefaRequestDTO;
import com.example.todo_api.dto.TarefaResponseDTO;
import com.example.todo_api.model.Usuario;
import com.example.todo_api.service.TarefaService;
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
public class TarefaController {

    private final TarefaService tarefaService;

    @PostMapping
    public ResponseEntity<TarefaResponseDTO> criarTarefa(
            @Valid @RequestBody TarefaRequestDTO requestDTO,
            @AuthenticationPrincipal Usuario usuario) {
        TarefaResponseDTO tarefaCriada = tarefaService.criarTarefa(requestDTO, usuario.getId());
        return new ResponseEntity<>(tarefaCriada, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TarefaResponseDTO>> listarTarefas(
            @AuthenticationPrincipal Usuario usuario) {
        List<TarefaResponseDTO> tarefas = tarefaService.listarTarefasDoUsuario(usuario.getId());
        return ResponseEntity.ok(tarefas);
    }

    @GetMapping("/concluidas")
    public ResponseEntity<List<TarefaResponseDTO>> listarTarefasConcluidas(
            @AuthenticationPrincipal Usuario usuario) {
        List<TarefaResponseDTO> tarefas = tarefaService.listarTarefasConcluidas(usuario.getId());
        return ResponseEntity.ok(tarefas);
    }

    @GetMapping("/pendentes/count")
    public ResponseEntity<Map<String, Long>> contarTarefasPendentes(
            @AuthenticationPrincipal Usuario usuario) {
        Long count = tarefaService.contarTarefasPendentes(usuario.getId());
        return ResponseEntity.ok(Map.of("total", count));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TarefaResponseDTO> buscarTarefaPorId(
            @PathVariable Long id,
            @AuthenticationPrincipal Usuario usuario) {
        TarefaResponseDTO tarefa = tarefaService.buscarTarefaPorId(id, usuario.getId());
        return ResponseEntity.ok(tarefa);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TarefaResponseDTO> atualizarTarefa(
            @PathVariable Long id,
            @Valid @RequestBody TarefaRequestDTO requestDTO,
            @AuthenticationPrincipal Usuario usuario) {
        TarefaResponseDTO tarefaAtualizada = tarefaService.atualizarTarefa(id, requestDTO, usuario.getId());
        return ResponseEntity.ok(tarefaAtualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTarefa(
            @PathVariable Long id,
            @AuthenticationPrincipal Usuario usuario) {
        tarefaService.deletarTarefa(id, usuario.getId());
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/concluir")
    public ResponseEntity<TarefaResponseDTO> marcarComoConcluida(
            @PathVariable Long id,
            @AuthenticationPrincipal Usuario usuario) {
        TarefaResponseDTO tarefa = tarefaService.marcarComoConcluida(id, usuario.getId());
        return ResponseEntity.ok(tarefa);
    }
}
