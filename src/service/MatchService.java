package service;

import db.DatabaseManager;
import model.Match;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MatchService {

    private final TipService tipService = new TipService();
    private final TeamService teamService = new TeamService();
    private final StandingService standingService = new StandingService();

    public List<Match> getUpcomingMatches() {
        List<Match> matches = new ArrayList<>();
        String sql = """
            SELECT m.id, m.home_team_id, m.away_team_id, m.match_date, m.match_time,
                   m.stage, m.stadium_id, m.status, m.broadcaster_id,
                   ht.name AS home_name, at.name AS away_name
            FROM matches m
            JOIN teams ht ON m.home_team_id = ht.id
            JOIN teams at ON m.away_team_id = at.id
            WHERE m.status = 'upcoming'
            ORDER BY m.match_date, m.match_time
        """;

        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Match match = new Match();
                match.setId(rs.getInt("id"));
                match.setHomeTeamId(rs.getInt("home_team_id"));
                match.setAwayTeamId(rs.getInt("away_team_id"));
                match.setMatchDate(java.time.LocalDate.parse(rs.getString("match_date")));

                String time = rs.getString("match_time");
                if (time != null && !time.isEmpty()) {
                    match.setMatchTime(java.time.LocalTime.parse(time));
                }

                match.setStage(rs.getString("stage"));
                match.setStadiumId(rs.getInt("stadium_id"));
                match.setStatus(rs.getString("status"));
                match.setBroadcasterId(rs.getInt("broadcaster_id"));
                match.setHomeTeamName(rs.getString("home_name"));
                match.setAwayTeamName(rs.getString("away_name"));

                matches.add(match);
            }

        } catch (SQLException e) {
            System.err.println("Fehler beim Laden der Spiele: " + e.getMessage());
        }
        return matches;
    }

    public Match getMatchById(int matchId) {
        String sql = "SELECT * FROM matches WHERE id = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, matchId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                Match match = new Match();

                // Da stadium_id und broadcaster_id jetzt NOT NULL sind, können wir direkt lesen
                match.setId(rs.getInt("id"));
                match.setHomeTeamId(rs.getInt("home_team_id"));
                match.setAwayTeamId(rs.getInt("away_team_id"));
                match.setStadiumId(rs.getInt("stadium_id"));
                match.setBroadcasterId(rs.getInt("broadcaster_id"));

                // Nur für home_score und away_score brauchen wir noch die sichere Methode (können NULL sein)
                match.setHomeScore(safeGetInteger(rs, "home_score"));
                match.setAwayScore(safeGetInteger(rs, "away_score"));

                String dateStr = rs.getString("match_date");
                if (dateStr != null && !dateStr.trim().isEmpty()) {
                    try { match.setMatchDate(java.time.LocalDate.parse(dateStr.trim())); } catch (Exception ignored) {}
                }

                String timeStr = rs.getString("match_time");
                if (timeStr != null && !timeStr.trim().isEmpty()) {
                    try { match.setMatchTime(java.time.LocalTime.parse(timeStr.trim())); } catch (Exception ignored) {}
                }

                match.setStage(rs.getString("stage"));
                match.setStatus(rs.getString("status"));

                match.setHomeTeamName(teamService.getTeamNameById(match.getHomeTeamId()));
                match.setAwayTeamName(teamService.getTeamNameById(match.getAwayTeamId()));

                return match;
            }

        } catch (Exception e) {
            System.err.println("Fehler beim Laden des Spiels (ID: " + matchId + "): " + e.getMessage());
        }
        return null;
    }

    public boolean updateMatchResult(int matchId, int homeScore, int awayScore) {
        String sql = """
            UPDATE matches
            SET home_score = ?, away_score = ?, status = 'played'
            WHERE id = ?
        """;
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, homeScore);
            pstmt.setInt(2, awayScore);
            pstmt.setInt(3, matchId);
            int updated = pstmt.executeUpdate();
            if (updated > 0) {
                tipService.updatePointsForMatch(matchId, homeScore, awayScore);
                standingService.updateStandingsAfterMatch(matchId, homeScore, awayScore); // ← NEU
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Fehler beim Eintragen des Ergebnisses: " + e.getMessage());
        }
        return false;
    }

    // ===================== HILFSMETHODE  =====================

    private Integer safeGetInteger(ResultSet rs, String column) {
        try {
            return rs.getObject(column, Integer.class);
        } catch (Exception e) {
            return null;
        }
    }
}