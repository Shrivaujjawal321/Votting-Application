package com.example.vottingApp.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Election {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private boolean active;

    @OneToMany(mappedBy = "election", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Candidate> candidates = new ArrayList<>();
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public List<Candidate> getCandidates() {
        return candidates;
    }
}
