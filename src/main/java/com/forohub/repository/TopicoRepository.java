package com.forohub.repository;

import com.forohub.entity.Topico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TopicoRepository extends JpaRepository<Topico, Long> {
    Page<Topico> findByCursoNombre(String nombreCurso, Pageable paginacion);

    boolean existsByTituloAndMensaje(String titulo, String mensaje);
}