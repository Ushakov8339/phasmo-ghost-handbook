package com.phasmo.backend.controller;

import com.phasmo.backend.model.Ghost;
import com.phasmo.backend.service.GhostService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ghosts")
public class GhostController {

    private final GhostService service;

    public GhostController(GhostService service) {
        this.service = service;
    }

    @GetMapping
    public List<Ghost> getAll(@RequestParam(required = false) String status) {
        if (status != null) {
            return service.getByStatus(status);
        }
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ghost> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Ghost add(@RequestBody Ghost ghost) {
        return service.add(ghost);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Ghost> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        String newStatus = body.get("status");
        if (newStatus == null) {
            return ResponseEntity.badRequest().build();
        }
        return service.updateStatus(id, newStatus)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (service.delete(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
