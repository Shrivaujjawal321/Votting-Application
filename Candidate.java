package com.example.vottingApp.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Candidate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ManyToOne
    private Election election;

    public void setElection(Election election) {
    }

    public String getName() {
        return name;
    }

    public Object getId() {
        return id;
    }

    public void setName(String name) {
    }
}
