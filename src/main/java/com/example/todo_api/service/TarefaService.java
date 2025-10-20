package com.example.todo_api.service;

import com.example.todo_api.dto.TarefaRequestDTO;
import com.example.todo_api.dto.TarefaResponseDTO;
import com.example.todo_api.model.Tarefa;
import com.example.todo_api.model.Usuario;
import com.example.todo_api.repository.TarefaRepository;
import com.example.todo_api.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class TarefaService {

    private final TarefaRepository tarefaRepository;
    private final UsuarioRepository usuarioRepository;

    @Transactional
    public TarefaResponseDTO criarTarefa(TarefaRequestDTO requestDTO, Long usuarioId) {
        log.info("Criando nova tarefa para o usuário ID: {}", usuarioId);

        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Usuário não encontrado com ID: " + usuarioId
                ));

        Tarefa tarefa = Tarefa.builder()
                .titulo(requestDTO.getTitulo())
                .descricao(requestDTO.getDescricao())
                .concluida(requestDTO.getConcluida() != null ? requestDTO.getConcluida() : false)
                .usuario(usuario)
                .build();

        Tarefa tarefaSalva = tarefaRepository.save(tarefa);
        log.info("Tarefa criada com sucesso. ID: {}", tarefaSalva.getId());

        return converterParaDTO(tarefaSalva);
    }

    @Transactional(readOnly = true)
    public List<TarefaResponseDTO> listarTarefasDoUsuario(Long usuarioId) {
        log.info("Listando todas as tarefas do usuário ID: {}", usuarioId);

        if (!usuarioRepository.existsById(usuarioId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Usuário não encontrado com ID: " + usuarioId
            );
        }

        List<Tarefa> tarefas = tarefaRepository.findByUsuarioIdAndConcluidaFalse(usuarioId);

        return tarefas.stream()
                .map(this::converterParaDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public TarefaResponseDTO buscarTarefaPorId(Long tarefaId, Long usuarioId) {
        log.info("Buscando tarefa ID: {} do usuário ID: {}", tarefaId, usuarioId);

        Tarefa tarefa = tarefaRepository.findById(tarefaId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Tarefa não encontrada com ID: " + tarefaId
                ));

        if (!tarefa.getUsuario().getId().equals(usuarioId)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Você não tem permissão para acessar esta tarefa"
            );
        }

        return converterParaDTO(tarefa);
    }

    @Transactional
    public TarefaResponseDTO atualizarTarefa(Long tarefaId, TarefaRequestDTO requestDTO, Long usuarioId) {
        log.info("Atualizando tarefa ID: {} do usuário ID: {}", tarefaId, usuarioId);

        Tarefa tarefa = tarefaRepository.findById(tarefaId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Tarefa não encontrada com ID: " + tarefaId
                ));

        if (!tarefa.getUsuario().getId().equals(usuarioId)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Você não tem permissão para atualizar esta tarefa"
            );
        }

        tarefa.setTitulo(requestDTO.getTitulo());
        tarefa.setDescricao(requestDTO.getDescricao());

        if (requestDTO.getConcluida() != null && requestDTO.getConcluida() && !tarefa.getConcluida()) {
            tarefa.concluir();
        } else if (requestDTO.getConcluida() != null && !requestDTO.getConcluida() && tarefa.getConcluida()) {
            tarefa.reabrir();
        }

        Tarefa tarefaAtualizada = tarefaRepository.save(tarefa);
        log.info("Tarefa ID: {} atualizada com sucesso", tarefaId);

        return converterParaDTO(tarefaAtualizada);
    }

    @Transactional
    public void deletarTarefa(Long tarefaId, Long usuarioId) {
        log.info("Deletando tarefa ID: {} do usuário ID: {}", tarefaId, usuarioId);

        Tarefa tarefa = tarefaRepository.findById(tarefaId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Tarefa não encontrada com ID: " + tarefaId
                ));

        if (!tarefa.getUsuario().getId().equals(usuarioId)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Você não tem permissão para deletar esta tarefa"
            );
        }

        tarefaRepository.delete(tarefa);
        log.info("Tarefa ID: {} deletada com sucesso", tarefaId);
    }

    @Transactional
    public TarefaResponseDTO marcarComoConcluida(Long tarefaId, Long usuarioId) {
        log.info("Marcando tarefa ID: {} como concluída", tarefaId);

        Tarefa tarefa = tarefaRepository.findById(tarefaId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Tarefa não encontrada com ID: " + tarefaId
                ));

        if (!tarefa.getUsuario().getId().equals(usuarioId)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Você não tem permissão para atualizar esta tarefa"
            );
        }

        tarefa.concluir();
        Tarefa tarefaAtualizada = tarefaRepository.save(tarefa);

        return converterParaDTO(tarefaAtualizada);
    }

    @Transactional(readOnly = true)
    public List<TarefaResponseDTO> listarTarefasConcluidas(Long usuarioId) {
        log.info("Listando tarefas concluídas do usuário ID: {}", usuarioId);

        List<Tarefa> tarefas = tarefaRepository.findByUsuarioIdAndConcluidaTrue(usuarioId);

        return tarefas.stream()
                .map(this::converterParaDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Long contarTarefasPendentes(Long usuarioId) {
        return tarefaRepository.countByUsuarioIdAndConcluidaFalse(usuarioId);
    }

    private TarefaResponseDTO converterParaDTO(Tarefa tarefa) {
        return TarefaResponseDTO.builder()
                .id(tarefa.getId())
                .titulo(tarefa.getTitulo())
                .descricao(tarefa.getDescricao())
                .concluida(tarefa.getConcluida())
                .dataCriacao(tarefa.getDataCriacao())
                .dataConclusao(tarefa.getDataConclusao())
                .usuarioId(tarefa.getUsuario().getId())
                .usuarioNome(tarefa.getUsuario().getNome())
                .build();
    }
}
