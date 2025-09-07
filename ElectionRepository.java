package com.example.vottingApp.Repository;

import com.example.vottingApp.Entity.Election;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
    public interface ElectionRepository extends JpaRepository<Election, Long> {}

