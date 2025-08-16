package com.forohub.controller;

import com.forohub.dto.TopicoDto;
import com.forohub.service.TopicoService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoService topicoService;

    @PostMapping
    @Transactional
    public ResponseEntity<TopicoDto> crearTopico(
            @RequestBody @Valid TopicoDto topicoDto,
            UriComponentsBuilder uriComponentsBuilder
    ) {
        var topicoCreado = topicoService.crearTopico(topicoDto);
        URI url = uriComponentsBuilder.path("/topicos/{id}").buildAndExpand(topicoCreado.id()).toUri();
        return ResponseEntity.created(url).body(topicoCreado);
    }

    @GetMapping
    public ResponseEntity<Page<TopicoDto>> listarTopicos(
            @PageableDefault(size = 10, sort = "fechaCreacion") Pageable paginacion
    ) {
        return ResponseEntity.ok(topicoService.listarTopicos(paginacion));
    }

    @GetMapping("/curso/{nombreCurso}")
    public ResponseEntity<Page<TopicoDto>> listarTopicosPorCurso(
            @PathVariable String nombreCurso,
            @PageableDefault(size = 10) Pageable paginacion
    ) {
        return ResponseEntity.ok(topicoService.listarTopicosPorCurso(nombreCurso, paginacion));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicoDto> detallarTopico(@PathVariable Long id) {
        return ResponseEntity.ok(topicoService.detallarTopico(id));
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<TopicoDto> actualizarTopico(
            @PathVariable Long id,
            @RequestBody @Valid TopicoDto topicoDto
    ) {
        return ResponseEntity.ok(topicoService.actualizarTopico(id, topicoDto));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> eliminarTopico(@PathVariable Long id) {
        topicoService.eliminarTopico(id);
        return ResponseEntity.noContent().build();
    }
}