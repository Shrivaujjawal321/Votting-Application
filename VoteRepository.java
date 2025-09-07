package com.example.vottingApp.Repository;

import com.example.vottingApp.Entity.Vote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VoteRepository extends JpaRepository<Vote, Long> {
    Optional<Vote> findByUserIdAndElectionId(String userId, Long electionId);
    long countByCandidateId(Long candidateId);}
