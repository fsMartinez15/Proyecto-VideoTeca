package com.videoteca.service;

import com.videoteca.model.Actor;
import com.videoteca.repository.ActorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ActorService {
    private final ActorRepository actorRepository;
    public ActorService(ActorRepository actorRepository) { this.actorRepository = actorRepository; }
    public List<Actor> findAll() { return actorRepository.findAll(); }
    public Optional<Actor> findById(Long id) { return actorRepository.findById(id); }
    public Actor save(Actor a) { return actorRepository.save(a); }
    public void delete(Long id) { actorRepository.deleteById(id); }
}
