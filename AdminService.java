package com.example.vottingApp.Service;

import com.example.vottingApp.Entity.*;
import com.example.vottingApp.Repository.*;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class AdminService {
    private final ElectionRepository electionRepo;
    private final CandidateRepository candidateRepo;

    public AdminService(ElectionRepository electionRepo, CandidateRepository candidateRepo) {
        this.electionRepo = electionRepo;
        this.candidateRepo = candidateRepo;
    }

    public Election createElection(String title) {
        Election election = new Election();
        election.setTitle(title);
        election.setActive(true);
        return electionRepo.save(election);
    }

    public Candidate addCandidate(Long electionId, String name) {
        Election election = electionRepo.findById(electionId)
                .orElseThrow(() -> new RuntimeException("Election not found"));
        Candidate candidate = new Candidate();
        candidate.setName(name);
        candidate.setElection(election);
        return candidateRepo.save(candidate);
    }

    public Map<String, Long> getResults(Long electionId) {
        Election election = electionRepo.findById(electionId)
                .orElseThrow(() -> new RuntimeException("Election not found"));

        Map<String, Long> results = new HashMap<>();
        for (Candidate c : election.getCandidates()) {
            results.put(c.getName(), (long) c.getId()); // placeholder, will update in UserService
        }
        return results;
    }
}
