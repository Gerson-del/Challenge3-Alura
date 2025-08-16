package com.forohub.service;

import com.forohub.dto.TopicoDto;
import com.forohub.entity.Topico;
import com.forohub.repository.TopicoRepository;
import com.forohub.repository.UsuarioRepository;
import com.forohub.repository.CursoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class TopicoService {

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private CursoRepository cursoRepository;

    @Transactional
    public TopicoDto crearTopico(TopicoDto topicoDto) {
        if (topicoRepository.existsByTituloAndMensaje(topicoDto.titulo(), topicoDto.mensaje())) {
            throw new IllegalArgumentException("Ya existe un tópico con el mismo título y mensaje");
        }

        var autor = usuarioRepository.findById(topicoDto.autorId())
                .orElseThrow(() -> new IllegalArgumentException("Autor no encontrado"));

        var curso = cursoRepository.findById(topicoDto.cursoId())
                .orElseThrow(() -> new IllegalArgumentException("Curso no encontrado"));

        var topico = new Topico();
        topico.setTitulo(topicoDto.titulo());
        topico.setMensaje(topicoDto.mensaje());
        topico.setAutor(autor);
        topico.setCurso(curso);

        var topicoGuardado = topicoRepository.save(topico);
        return new TopicoDto(
                topicoGuardado.getId(),
                topicoGuardado.getTitulo(),
                topicoGuardado.getMensaje(),
                topicoGuardado.getFechaCreacion().toString(),
                topicoGuardado.getStatus(),
                topicoGuardado.getAutor().getId(),
                topicoGuardado.getCurso().getId()
        );
    }

    public Page<TopicoDto> listarTopicos(Pageable paginacion) {
        return topicoRepository.findAll(paginacion)
                .map(topico -> new TopicoDto(
                        topico.getId(),
                        topico.getTitulo(),
                        topico.getMensaje(),
                        topico.getFechaCreacion().toString(),
                        topico.getStatus(),
                        topico.getAutor().getId(),
                        topico.getCurso().getId()
                ));
    }

    public Page<TopicoDto> listarTopicosPorCurso(String nombreCurso, Pageable paginacion) {
        return topicoRepository.findByCursoNombre(nombreCurso, paginacion)
                .map(topico -> new TopicoDto(
                        topico.getId(),
                        topico.getTitulo(),
                        topico.getMensaje(),
                        topico.getFechaCreacion().toString(),
                        topico.getStatus(),
                        topico.getAutor().getId(),
                        topico.getCurso().getId()
                ));
    }

    public TopicoDto detallarTopico(Long id) {
        var topico = topicoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tópico no encontrado"));

        return new TopicoDto(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaCreacion().toString(),
                topico.getStatus(),
                topico.getAutor().getId(),
                topico.getCurso().getId()
        );
    }

    @Transactional
    public TopicoDto actualizarTopico(Long id, TopicoDto topicoDto) {
        var topico = topicoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tópico no encontrado"));

        var autor = usuarioRepository.findById(topicoDto.autorId())
                .orElseThrow(() -> new IllegalArgumentException("Autor no encontrado"));

        var curso = cursoRepository.findById(topicoDto.cursoId())
                .orElseThrow(() -> new IllegalArgumentException("Curso no encontrado"));

        topico.setTitulo(topicoDto.titulo());
        topico.setMensaje(topicoDto.mensaje());
        topico.setStatus(topicoDto.status());
        topico.setAutor(autor);
        topico.setCurso(curso);

        var topicoActualizado = topicoRepository.save(topico);
        return new TopicoDto(
                topicoActualizado.getId(),
                topicoActualizado.getTitulo(),
                topicoActualizado.getMensaje(),
                topicoActualizado.getFechaCreacion().toString(),
                topicoActualizado.getStatus(),
                topicoActualizado.getAutor().getId(),
                topicoActualizado.getCurso().getId()
        );
    }

    @Transactional
    public void eliminarTopico(Long id) {
        if (!topicoRepository.existsById(id)) {
            throw new IllegalArgumentException("Tópico no encontrado");
        }
        topicoRepository.deleteById(id);
    }
}