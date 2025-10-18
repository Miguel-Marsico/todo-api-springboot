package com.example.todo_api.controller;

import com.example.todo_api.dto.TarefaRequestDTO;
import com.example.todo_api.dto.TarefaResponseDTO;
import com.example.todo_api.service.TarefaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tarefas")
@RequiredArgsConstructor
public class TarefaController {

    private final TarefaService tarefaService;

    // TODO: Substituir por autenticação JWT
    private static final Long USUARIO_ID_TEMPORARIO = 1L;

    @PostMapping
    public ResponseEntity<TarefaResponseDTO> criarTarefa(@Valid @RequestBody TarefaRequestDTO requestDTO) {
        TarefaResponseDTO tarefaCriada = tarefaService.criarTarefa(requestDTO, USUARIO_ID_TEMPORARIO);
        return new ResponseEntity<>(tarefaCriada, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TarefaResponseDTO>> listarTarefas() {
        List<TarefaResponseDTO> tarefas = tarefaService.listarTarefasDoUsuario(USUARIO_ID_TEMPORARIO);
        return ResponseEntity.ok(tarefas);
    }

    @GetMapping("/concluidas")
    public ResponseEntity<List<TarefaResponseDTO>> listarTarefasConcluidas() {
        List<TarefaResponseDTO> tarefas = tarefaService.listarTarefasConcluidas(USUARIO_ID_TEMPORARIO);
        return ResponseEntity.ok(tarefas);
    }

    @GetMapping("/pendentes/count")
    public ResponseEntity<Map<String, Long>> contarTarefasPendentes() {
        Long count = tarefaService.contarTarefasPendentes(USUARIO_ID_TEMPORARIO);
        return ResponseEntity.ok(Map.of("total", count));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TarefaResponseDTO> buscarTarefaPorId(@PathVariable Long id) {
        TarefaResponseDTO tarefa = tarefaService.buscarTarefaPorId(id, USUARIO_ID_TEMPORARIO);
        return ResponseEntity.ok(tarefa);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TarefaResponseDTO> atualizarTarefa(
            @PathVariable Long id,
            @Valid @RequestBody TarefaRequestDTO requestDTO) {
        TarefaResponseDTO tarefaAtualizada = tarefaService.atualizarTarefa(id, requestDTO, USUARIO_ID_TEMPORARIO);
        return ResponseEntity.ok(tarefaAtualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTarefa(@PathVariable Long id) {
        tarefaService.deletarTarefa(id, USUARIO_ID_TEMPORARIO);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/concluir")
    public ResponseEntity<TarefaResponseDTO> marcarComoConcluida(@PathVariable Long id) {
        TarefaResponseDTO tarefa = tarefaService.marcarComoConcluida(id, USUARIO_ID_TEMPORARIO);
        return ResponseEntity.ok(tarefa);
    }
}
