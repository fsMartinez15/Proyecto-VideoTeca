package com.videoteca.controller;

import com.videoteca.model.Actor;
import com.videoteca.service.ActorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/actores")
public class ActorController {
    private final ActorService actorService;
    public ActorController(ActorService actorService) { this.actorService = actorService; }

    @GetMapping
    public List<Actor> all() { return actorService.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Actor> getOne(@PathVariable Long id) {
        return actorService.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Actor> create(@RequestBody Actor a) {
        return ResponseEntity.status(201).body(actorService.save(a));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Actor> update(@PathVariable Long id, @RequestBody Actor a) {
        return actorService.findById(id).map(existing -> {
            existing.setNombre(a.getNombre());
            existing.setNacionalidad(a.getNacionalidad());
            return ResponseEntity.ok(actorService.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        actorService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
