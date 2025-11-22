package com.videoteca.service;

import com.videoteca.model.Actor;
import com.videoteca.model.Genero;
import com.videoteca.model.Pelicula;
import com.videoteca.repository.ActorRepository;
import com.videoteca.repository.GeneroRepository;
import com.videoteca.repository.PeliculaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class PeliculaService {
    private final PeliculaRepository peliculaRepository;
    private final GeneroRepository generoRepository;
    private final ActorRepository actorRepository;

    public PeliculaService(PeliculaRepository peliculaRepository, GeneroRepository generoRepository, ActorRepository actorRepository) {
        this.peliculaRepository = peliculaRepository;
        this.generoRepository = generoRepository;
        this.actorRepository = actorRepository;
    }

    public List<Pelicula> findAll() { return peliculaRepository.findAll(); }
    public Optional<Pelicula> findById(Long id) { return peliculaRepository.findById(id); }
    public Pelicula save(Pelicula p) {
        if (p.getGenero() != null && p.getGenero().getIdGenero() != null) {
            generoRepository.findById(p.getGenero().getIdGenero()).ifPresent(p::setGenero);
        }
        return peliculaRepository.save(p);
    }
    public void delete(Long id) { peliculaRepository.deleteById(id); }

    public Pelicula assignActors(Long peliculaId, Set<Long> actorIds) {
        Pelicula pelicula = peliculaRepository.findById(peliculaId).orElseThrow();
        for (Long aid : actorIds) {
            Actor actor = actorRepository.findById(aid).orElseThrow();
            pelicula.getActores().add(actor);
        }
        return peliculaRepository.save(pelicula);
    }
}
