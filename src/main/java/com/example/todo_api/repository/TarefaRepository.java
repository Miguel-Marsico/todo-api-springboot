package com.example.todo_api.repository;

import com.example.todo_api.model.Tarefa;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {

    Page<Tarefa> findByUsuarioId(Long usuarioId, Pageable pageable);

    List<Tarefa> findByUsuarioIdAndConcluidaTrue(Long usuarioId);

    List<Tarefa> findByUsuarioIdAndConcluidaFalse(Long usuarioId);

    Page<Tarefa> findByUsuarioAndConcluida(Long usuarioId, Boolean concluida, Pageable pageable);

    @Query("SELECT t FROM Tarefa t WHERE t.usuario.id = :usuarioId " +
            "AND t.dataCriacao BETWEEN :inicio AND :fim")
    List<Tarefa> findByUsuarioIdAndDataCriacaoBetween(
        @Param("usuarioId") Long usuarioId,
        @Param("inicio") LocalDateTime inicio,
        @Param("fim") LocalDateTime fim
    );

    Page<Tarefa> findByUsuarioIdAndTituloContainingIgnoreCase(
            Long usuarioID,
            String titulo,
            Pageable pageable
    );

    long countByUsuarioIdAndConcluidaFalse(Long usuarioId);
}
