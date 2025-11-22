package com.videoteca.controller;

import com.videoteca.model.Pelicula;
import com.videoteca.service.PeliculaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/peliculas")
public class PeliculaController {
    private final PeliculaService peliculaService;
    public PeliculaController(PeliculaService peliculaService) { this.peliculaService = peliculaService; }

    @GetMapping
    public List<Pelicula> all() { return peliculaService.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Pelicula> getOne(@PathVariable Long id) {
        return peliculaService.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Pelicula> create(@RequestBody Pelicula p) {
        Pelicula saved = peliculaService.save(p);
        return ResponseEntity.status(201).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pelicula> update(@PathVariable Long id, @RequestBody Pelicula p) {
        return peliculaService.findById(id).map(existing -> {
            existing.setTitulo(p.getTitulo());
            existing.setAnioEstreno(p.getAnioEstreno());
            existing.setSinopsis(p.getSinopsis());
            existing.setGenero(p.getGenero());
            Pelicula updated = peliculaService.save(existing);
            return ResponseEntity.ok(updated);
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        peliculaService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/actores")
    public ResponseEntity<Pelicula> assignActors(@PathVariable Long id, @RequestBody Set<Long> actorIds) {
        try {
            Pelicula p = peliculaService.assignActors(id, actorIds);
            return ResponseEntity.ok(p);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
