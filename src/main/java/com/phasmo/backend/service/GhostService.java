package com.phasmo.backend.service;

import com.phasmo.backend.model.Ghost;
import com.phasmo.backend.repository.GhostRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Optional;

@Service
public class GhostService {

    private final GhostRepository repository;

    public GhostService(GhostRepository repository) {
        this.repository = repository;
    }

    @PostConstruct
    public void init() throws IOException {
        if (repository.count() == 0) {
            ObjectMapper mapper = new ObjectMapper();
            InputStream stream = new ClassPathResource("data/ghosts.json").getInputStream();
            List<Ghost> loaded = mapper.readValue(stream, new TypeReference<List<Ghost>>() {});
            for (Ghost g : loaded) {
                g.setId(null);
                if (g.getStatus() == null) {
                    g.setStatus("active");
                }
            }
            repository.saveAll(loaded);
        }
    }

    public List<Ghost> getAll() {
        return repository.findAll();
    }

    public List<Ghost> getByStatus(String status) {
        return repository.findByStatus(status);
    }

    public Optional<Ghost> getById(Long id) {
        return repository.findById(id);
    }

    public Ghost add(Ghost ghost) {
        if (ghost.getStatus() == null) {
            ghost.setStatus("active");
        }
        return repository.save(ghost);
    }

    public Optional<Ghost> updateStatus(Long id, String newStatus) {
        return repository.findById(id).map(g -> {
            g.setStatus(newStatus);
            return repository.save(g);
        });
    }

    public boolean delete(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
