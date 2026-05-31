package service;

import db.DatabaseManager;
import model.Standing;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StandingService {

    /**
     * Wird aufgerufen, nachdem ein Ergebnis eingetragen wurde.
     * Aktualisiert die Gruppentabelle für beide Teams.
     */
    public void updateStandingsAfterMatch(int matchId, int homeScore, int awayScore) {
        String matchSql = """
            SELECT group_id, home_team_id, away_team_id 
            FROM matches 
            WHERE id = ?
        """;

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement matchStmt = conn.prepareStatement(matchSql)) {

            matchStmt.setInt(1, matchId);
            ResultSet rs = matchStmt.executeQuery();

            if (rs.next()) {
                int groupId = rs.getInt("group_id");
                int homeTeamId = rs.getInt("home_team_id");
                int awayTeamId = rs.getInt("away_team_id");

                updateOrInsertStanding(conn, groupId, homeTeamId, homeScore, awayScore);
                updateOrInsertStanding(conn, groupId, awayTeamId, awayScore, homeScore);
            }

        } catch (SQLException e) {
            System.err.println("Fehler beim Aktualisieren der Tabelle: " + e.getMessage());
        }
    }

    /**
     * Aktualisiert oder legt einen Eintrag in der standings-Tabelle an.
     * Verwendet nur die übergebene Verbindung.
     */
    private void updateOrInsertStanding(Connection conn, int groupId, int teamId,
                                        int goalsFor, int goalsAgainst) throws SQLException {

        String checkSql = "SELECT id FROM standings WHERE group_id = ? AND team_id = ?";
        try (PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
            checkStmt.setInt(1, groupId);
            checkStmt.setInt(2, teamId);
            ResultSet rs = checkStmt.executeQuery();

            int wins = 0, draws = 0, losses = 0, points = 0;

            if (goalsFor > goalsAgainst) {
                wins = 1;
                points = 3;
            } else if (goalsFor == goalsAgainst) {
                draws = 1;
                points = 1;
            } else {
                losses = 1;
            }

            if (rs.next()) {
                // UPDATE
                String updateSql = """
                    UPDATE standings 
                    SET played = played + 1,
                        wins = wins + ?,
                        draws = draws + ?,
                        losses = losses + ?,
                        goals_for = goals_for + ?,
                        goals_against = goals_against + ?,
                        points = points + ?
                    WHERE group_id = ? AND team_id = ?
                """;
                try (PreparedStatement updateStmt = conn.prepareStatement(updateSql)) {
                    updateStmt.setInt(1, wins);
                    updateStmt.setInt(2, draws);
                    updateStmt.setInt(3, losses);
                    updateStmt.setInt(4, goalsFor);
                    updateStmt.setInt(5, goalsAgainst);
                    updateStmt.setInt(6, points);
                    updateStmt.setInt(7, groupId);
                    updateStmt.setInt(8, teamId);
                    updateStmt.executeUpdate();
                }
            } else {
                // INSERT
                String insertSql = """
                    INSERT INTO standings 
                    (group_id, team_id, played, wins, draws, losses, goals_for, goals_against, points)
                    VALUES (?, ?, 1, ?, ?, ?, ?, ?, ?)
                """;
                try (PreparedStatement insertStmt = conn.prepareStatement(insertSql)) {
                    insertStmt.setInt(1, groupId);
                    insertStmt.setInt(2, teamId);
                    insertStmt.setInt(3, wins);
                    insertStmt.setInt(4, draws);
                    insertStmt.setInt(5, losses);
                    insertStmt.setInt(6, goalsFor);
                    insertStmt.setInt(7, goalsAgainst);
                    insertStmt.setInt(8, points);
                    insertStmt.executeUpdate();
                }
            }
        }
    }

    /**
     * Gibt die aktuelle Tabelle einer Gruppe zurück (sortiert nach Punkten).
     */
    public List<Standing> getStandingsByGroup(int groupId) {
        List<Standing> standings = new ArrayList<>();
        String sql = """
            SELECT s.*, t.name 
            FROM standings s
            JOIN teams t ON s.team_id = t.id
            WHERE s.group_id = ?
            ORDER BY s.points DESC, (s.goals_for - s.goals_against) DESC, s.goals_for DESC
        """;

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, groupId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Standing s = new Standing();
                s.setTeamId(rs.getInt("team_id"));
                s.setTeamName(rs.getString("name"));
                s.setPlayed(rs.getInt("played"));
                s.setWins(rs.getInt("wins"));
                s.setDraws(rs.getInt("draws"));
                s.setLosses(rs.getInt("losses"));
                s.setGoalsFor(rs.getInt("goals_for"));
                s.setGoalsAgainst(rs.getInt("goals_against"));
                s.setPoints(rs.getInt("points"));
                standings.add(s);
            }

        } catch (SQLException e) {
            System.err.println("Fehler beim Laden der Tabelle: " + e.getMessage());
        }
        return standings;
    }

    /**
     * Initialisiert die Gruppentabelle automatisch beim Start,
     * falls noch keine Einträge vorhanden sind.
     */
    public void initializeStandingsIfEmpty() {
        try (Connection conn = DatabaseManager.getConnection()) {

            String countSql = "SELECT COUNT(*) FROM standings";
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(countSql)) {

                if (rs.next() && rs.getInt(1) > 0) {
                    return; // Bereits initialisiert
                }
            }

            String insertSql = """
                INSERT OR IGNORE INTO standings (group_id, team_id)
                SELECT DISTINCT group_id, home_team_id FROM matches
                UNION
                SELECT DISTINCT group_id, away_team_id FROM matches
            """;

            try (Statement insertStmt = conn.createStatement()) {
                int inserted = insertStmt.executeUpdate(insertSql);
                if (inserted > 0) {
                    System.out.println("Gruppentabelle initialisiert: " + inserted + " Teams eingetragen.");
                }
            }

        } catch (SQLException e) {
            System.err.println("Fehler beim Initialisieren der Gruppentabelle: " + e.getMessage());
        }
    }
}