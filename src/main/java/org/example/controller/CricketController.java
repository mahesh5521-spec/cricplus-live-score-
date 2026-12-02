package org.example.controller;
import org.example.entity.LiveScore;
import org.example.entity.Match;
import org.example.repository.LiveScoreRepository;
import org.example.repository.MatchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cricket")
@CrossOrigin(origins = "*")

public class CricketController {
    @Autowired
    private MatchRepository matchRepository;

    @Autowired
    private LiveScoreRepository liveScoreRepository;

    // 1. కొత్త మ్యాచ్ క్రియేట్ చేయడానికి
    @PostMapping("/matches")
    public Match createMatch(@RequestBody Match match) {
        return matchRepository.save(match);
    }

    // 2. అన్ని మ్యాచ్‌లను చూడటానికి
    @GetMapping("/matches")
    public List<Match> getAllMatches() {
        return matchRepository.findAll();
    }

    // 3. లైవ్ స్కోర్ అప్‌డేట్ చేయడానికి
    @PostMapping("/scores/{matchId}")
    public LiveScore addScore(@PathVariable Integer matchId, @RequestBody LiveScore score) {
        Match match = matchRepository.findById(matchId).orElseThrow();
        score.setMatch(match);
        return liveScoreRepository.save(score);
    }

    // 4. ఒక మ్యాచ్ లైవ్ స్కోర్ చూడటానికి
    @GetMapping("/scores/{matchId}")
    public List<LiveScore> getScores(@PathVariable Integer matchId) {
        return liveScoreRepository.findByMatchMatchId(matchId);
    }
}
