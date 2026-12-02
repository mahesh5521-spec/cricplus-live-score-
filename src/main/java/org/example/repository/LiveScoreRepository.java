package org.example.repository;

import org.example.entity.LiveScore;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LiveScoreRepository extends JpaRepository<LiveScore, Integer> {
    List<LiveScore> findByMatchMatchId(Integer matchId);
}
