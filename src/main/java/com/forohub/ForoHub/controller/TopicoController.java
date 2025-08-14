package com.forohub.ForoHub.controller;

import com.forohub.ForoHub.DTO.TopicoRequest;
import com.forohub.ForoHub.DTO.TopicoResponse;
import com.forohub.ForoHub.model.Topico;
import com.forohub.ForoHub.model.Usuario;
import com.forohub.ForoHub.model.Curso;
import com.forohub.ForoHub.repository.TopicoRepository;
import com.forohub.ForoHub.repository.UsuarioRepository;
import com.forohub.ForoHub.repository.CursoRepository;
import com.forohub.ForoHub.DTO.TopicoUpdateRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import jakarta.validation.Valid;


import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private CursoRepository cursoRepository;

    @PostMapping
    public ResponseEntity<?> registrar(@Valid @RequestBody TopicoRequest datos) {
        if (topicoRepository.existsByTituloAndMensaje(datos.titulo(), datos.mensaje())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Tópico duplicado");
        }

        Usuario autor = usuarioRepository.findById(datos.autorId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Autor no encontrado"));

        Curso curso = cursoRepository.findById(datos.cursoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Curso no encontrado"));

        Topico topico = new Topico();
        topico.setTitulo(datos.titulo());
        topico.setMensaje(datos.mensaje());
        topico.setAutor(autor);
        topico.setCurso(curso);

        topicoRepository.save(topico);

        return ResponseEntity.status(HttpStatus.CREATED).body("Tópico registrado con éxito");
    }
    @GetMapping
    public List<TopicoResponse> listar() {
        return topicoRepository.findAll().stream().map(topico ->
                new TopicoResponse(
                        topico.getTitulo(),
                        topico.getMensaje(),
                        topico.getFechaCreacion(),
                        topico.getStatus().name(),
                        topico.getAutor().getNombre(),
                        topico.getCurso().getNombre()
                )
        ).toList();
    }
    @GetMapping("/{id}")
    public TopicoResponse detalle(@PathVariable Long id) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tópico no encontrado"));
        return new TopicoResponse(topico);
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody @Valid TopicoUpdateRequest datos) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tópico no encontrado"));

        if (datos.titulo() != null && datos.mensaje() != null &&
                topicoRepository.existsByTituloAndMensaje(datos.titulo(), datos.mensaje())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Tópico duplicado");
        }

        if (datos.titulo() != null) topico.setTitulo(datos.titulo());
        if (datos.mensaje() != null) topico.setMensaje(datos.mensaje());

        topicoRepository.save(topico);

        return ResponseEntity.ok(new TopicoResponse(topico));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        Optional<Topico> topicoOptional = topicoRepository.findById(id);

        if (topicoOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Tópico no encontrado");
        }

        topicoRepository.deleteById(id);
        return ResponseEntity.noContent().build(); // 204 No Content
    }
}