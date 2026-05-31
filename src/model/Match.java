package model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Match {
    private int id;
    private int homeTeamId;
    private int awayTeamId;
    private LocalDate matchDate;
    private LocalTime matchTime;
    private int stadiumId;
    private String stage;
    private String groupName;
    private String status;           // "upcoming" oder "played"
    private Integer homeScore;
    private Integer awayScore;
    private int broadcasterId;
    private String homeTeamName;
    private String awayTeamName;


    public Match() {}

    // Getter & Setter (alle Felder)
    public String getHomeTeamName() { return homeTeamName; }
    public void setHomeTeamName(String homeTeamName) { this.homeTeamName = homeTeamName; }

    public String getAwayTeamName() { return awayTeamName; }
    public void setAwayTeamName(String awayTeamName) { this.awayTeamName = awayTeamName; }
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getHomeTeamId() { return homeTeamId; }
    public void setHomeTeamId(int homeTeamId) { this.homeTeamId = homeTeamId; }

    public int getAwayTeamId() { return awayTeamId; }
    public void setAwayTeamId(int awayTeamId) { this.awayTeamId = awayTeamId; }

    public LocalDate getMatchDate() { return matchDate; }
    public void setMatchDate(LocalDate matchDate) { this.matchDate = matchDate; }

    public LocalTime getMatchTime() { return matchTime; }
    public void setMatchTime(LocalTime matchTime) { this.matchTime = matchTime; }

    public int getStadiumId() { return stadiumId; }
    public void setStadiumId(int stadiumId) { this.stadiumId = stadiumId; }

    public String getStage() { return stage; }
    public void setStage(String stage) { this.stage = stage; }

    public String getGroupName() { return groupName; }
    public void setGroupName(String groupName) { this.groupName = groupName; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Integer getHomeScore() { return homeScore; }
    public void setHomeScore(Integer homeScore) { this.homeScore = homeScore; }

    public Integer getAwayScore() { return awayScore; }
    public void setAwayScore(Integer awayScore) { this.awayScore = awayScore; }

    public int getBroadcasterId() { return broadcasterId; }
    public void setBroadcasterId(int broadcasterId) { this.broadcasterId = broadcasterId; }

    @Override
    public String toString() {
        return "Match " + id + ": " + homeTeamId + " vs " + awayTeamId + " am " + matchDate;
    }
}