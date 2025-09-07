package com.example.vottingApp.Entity;

import com.example.vottingApp.Entity.Candidate;
import com.example.vottingApp.Entity.Election;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"userId", "election_id"}))
public class Vote {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userId;

    @ManyToOne
    private Election election;

    @ManyToOne
    private Candidate candidate;

    public void setElection(Election election) {
    }

    public void setUserId(String userId) {
    }

    public void setCandidate(Candidate candidate) {

    }
}
