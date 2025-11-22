package com.videoteca.controller;

import com.videoteca.model.Genero;
import com.videoteca.service.GeneroService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/generos")
public class GeneroController {
    private final GeneroService generoService;
    public GeneroController(GeneroService generoService) { this.generoService = generoService; }

    @GetMapping
    public List<Genero> all() { return generoService.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Genero> getOne(@PathVariable Long id) {
        return generoService.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Genero> create(@RequestBody Genero g) {
        return ResponseEntity.status(201).body(generoService.save(g));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Genero> update(@PathVariable Long id, @RequestBody Genero g) {
        return generoService.findById(id).map(existing -> {
            existing.setDescripcion(g.getDescripcion());
            return ResponseEntity.ok(generoService.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        generoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
