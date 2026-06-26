package com.phasmo.backend.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "ghosts")
public class Ghost {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ElementCollection
    @CollectionTable(name = "ghost_evidence", joinColumns = @JoinColumn(name = "ghost_id"))
    @Column(name = "evidence")
    private List<String> evidence;

    private String speed;
    private String huntSanity;

    @Column(length = 1000)
    private String note;

    private String status;

    public Ghost() {}

    public Ghost(Long id, String name, List<String> evidence, String speed, String huntSanity, String note, String status) {
        this.id = id;
        this.name = name;
        this.evidence = evidence;
        this.speed = speed;
        this.huntSanity = huntSanity;
        this.note = note;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<String> getEvidence() { return evidence; }
    public void setEvidence(List<String> evidence) { this.evidence = evidence; }

    public String getSpeed() { return speed; }
    public void setSpeed(String speed) { this.speed = speed; }

    public String getHuntSanity() { return huntSanity; }
    public void setHuntSanity(String huntSanity) { this.huntSanity = huntSanity; }

    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
