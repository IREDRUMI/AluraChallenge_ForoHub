package com.foro.hub.controller;

import com.foro.hub.domain.curso.CursoRepository;
import com.foro.hub.domain.topico.*;
import com.foro.hub.domain.usuario.Usuario;
import com.foro.hub.domain.usuario.UsuarioRepository;
import com.foro.hub.repository.TopicoRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/topicos")
@RequiredArgsConstructor
public class TopicoController {

    private final TopicoRepository topicoRepository;
    private final UsuarioRepository usuarioRepository;
    private final CursoRepository cursoRepository;

    @PostMapping
    @Transactional
    public ResponseEntity<?> registrar(@RequestBody @Valid DatosRegistroTopico datos,
                                       UriComponentsBuilder uriComponentsBuilder) {
        if (topicoRepository.existsByTituloAndMensaje(datos.titulo(), datos.mensaje())) {
            return ResponseEntity.badRequest().body("Ya existe un tÃ³pico con el mismo tÃ­tulo y mensaje");
        }

        var autor = (Usuario) usuarioRepository.findById(datos.autorId()).orElseThrow();
        var curso = cursoRepository.findById(datos.cursoId()).orElseThrow();

        var topico = new Topico(datos, autor, curso);
        topicoRepository.save(topico);

        var uri = uriComponentsBuilder.path("/topicos/{id}").buildAndExpand(topico.getId()).toUri();
        return ResponseEntity.created(uri).body(new DatosRespuestaTopico(topico));
    }

    @GetMapping
    public ResponseEntity<Page<DatosListadoTopico>> listar(@PageableDefault(size = 10, sort = {"fechaCreacion"}) Pageable paginacion) {
        var page = topicoRepository.findAll(paginacion).map(DatosListadoTopico::new);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> detallar(@PathVariable Long id) {
        var topicoOptional = topicoRepository.findById(id);
        if (topicoOptional.isEmpty()) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(new DatosRespuestaTopico(topicoOptional.get()));
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody @Valid DatosActualizarTopico datos) {
        var topicoOptional = topicoRepository.findById(id);
        if (topicoOptional.isEmpty()) return ResponseEntity.notFound().build();

        var topico = topicoOptional.get();
        var curso = datos.cursoId() != null ? cursoRepository.findById(datos.cursoId()).orElseThrow() : null;

        topico.actualizarDatos(datos, curso);
        return ResponseEntity.ok(new DatosRespuestaTopico(topico));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        var topicoOptional = topicoRepository.findById(id);
        if (topicoOptional.isEmpty()) return ResponseEntity.notFound().build();

        topicoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}