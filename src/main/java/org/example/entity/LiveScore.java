package org.example.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "live_scores")
public class LiveScore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "score_id")
    private Integer scoreId;

    @ManyToOne
    @JoinColumn(name = "match_id")
    private Match match;

    @Column(name = "batting_team")
    private String battingTeam;

    @Column(name = "runs")
    private Integer runs = 0;

    @Column(name = "wickets")
    private Integer wickets = 0;

    @Column(name = "overs")
    private Double overs = 0.0;

    // Getters and Setters
    public Integer getScoreId() { return scoreId; }
    public void setScoreId(Integer scoreId) { this.scoreId = scoreId; }

    public Match getMatch() { return match; }
    public void setMatch(Match match) { this.match = match; }

    public String getBattingTeam() { return battingTeam; }
    public void setBattingTeam(String battingTeam) { this.battingTeam = battingTeam; }

    public Integer getRuns() { return runs; }
    public void setRuns(Integer runs) { this.runs = runs; }

    public Integer getWickets() { return wickets; }
    public void setWickets(Integer wickets) { this.wickets = wickets; }

    public Double getOvers() { return overs; }
    public void setOvers(Double overs) { this.overs = overs; }
}
