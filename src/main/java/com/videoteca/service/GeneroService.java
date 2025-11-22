package com.videoteca.service;

import com.videoteca.model.Genero;
import com.videoteca.repository.GeneroRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GeneroService {
    private final GeneroRepository generoRepository;
    public GeneroService(GeneroRepository generoRepository) { this.generoRepository = generoRepository; }
    public List<Genero> findAll() { return generoRepository.findAll(); }
    public Optional<Genero> findById(Long id) { return generoRepository.findById(id); }
    public Genero save(Genero g) { return generoRepository.save(g); }
    public void delete(Long id) { generoRepository.deleteById(id); }
}
