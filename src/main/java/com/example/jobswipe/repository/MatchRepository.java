package com.example.jobswipe.repository;

import com.example.jobswipe.model.Match;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MatchRepository extends JpaRepository<Match, Long> {
}
