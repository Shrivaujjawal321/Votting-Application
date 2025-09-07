package com.example.vottingApp.Service;

import com.example.vottingApp.Entity.*;
import com.example.vottingApp.Repository.*;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final VoteRepository voteRepo;
    private final ElectionRepository electionRepo;
    private final CandidateRepository candidateRepo;

    public UserService(VoteRepository voteRepo, ElectionRepository electionRepo, CandidateRepository candidateRepo) {
        this.voteRepo = voteRepo;
        this.electionRepo = electionRepo;
        this.candidateRepo = candidateRepo;
    }

    public Vote castVote(String userId, Long electionId, Long candidateId) {
        if (voteRepo.findByUserIdAndElectionId(userId, electionId).isPresent()) {
            throw new RuntimeException("User already voted in this election");
        }

        Election election = electionRepo.findById(electionId)
                .orElseThrow(() -> new RuntimeException("Election not found"));

        Candidate candidate = candidateRepo.findById(candidateId)
                .orElseThrow(() -> new RuntimeException("Candidate not found"));

        Vote vote = new Vote();
        vote.setUserId(userId);
        vote.setElection(election);
        vote.setCandidate(candidate);
        return voteRepo.save(vote);
    }

    public long countVotes(Long candidateId) {
        return voteRepo.countByCandidateId(candidateId);
    }
}
