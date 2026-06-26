package com.phasmo.backend.repository;

import com.phasmo.backend.model.Ghost;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GhostRepository extends JpaRepository<Ghost, Long> {
    List<Ghost> findByStatus(String status);
}
