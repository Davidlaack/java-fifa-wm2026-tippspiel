package model;

public class Tip {
    private int id;
    private int userId;
    private int matchId;
    private int homeTip;
    private int awayTip;
    private int points;

    public Tip() {}

    // Getter & Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getMatchId() { return matchId; }
    public void setMatchId(int matchId) { this.matchId = matchId; }

    public int getHomeTip() { return homeTip; }
    public void setHomeTip(int homeTip) { this.homeTip = homeTip; }

    public int getAwayTip() { return awayTip; }
    public void setAwayTip(int awayTip) { this.awayTip = awayTip; }

    public int getPoints() { return points; }
    public void setPoints(int points) { this.points = points; }
}