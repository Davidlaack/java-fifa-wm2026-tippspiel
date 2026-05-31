package service;

import db.DatabaseManager;
import model.Tip;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TipService {

    public boolean placeOrUpdateTip(int userId, int matchId, int homeTip, int awayTip) {
        String sql = """
            INSERT INTO tips (user_id, match_id, home_tip, away_tip, updated_at)
            VALUES (?, ?, ?, ?, CURRENT_TIMESTAMP)
            ON CONFLICT(user_id, match_id) DO UPDATE SET
                home_tip = excluded.home_tip,
                away_tip = excluded.away_tip,
                updated_at = CURRENT_TIMESTAMP
        """;

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);
            pstmt.setInt(2, matchId);
            pstmt.setInt(3, homeTip);
            pstmt.setInt(4, awayTip);
            pstmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.err.println("Fehler beim Speichern des Tipps: " + e.getMessage());
            return false;
        }
    }

    public List<Tip> getTipsByUser(int userId) {
        List<Tip> tips = new ArrayList<>();
        String sql = "SELECT * FROM tips WHERE user_id = ? ORDER BY updated_at DESC";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Tip tip = new Tip();
                tip.setId(rs.getInt("id"));
                tip.setUserId(rs.getInt("user_id"));
                tip.setMatchId(rs.getInt("match_id"));
                tip.setHomeTip(rs.getInt("home_tip"));
                tip.setAwayTip(rs.getInt("away_tip"));
                tip.setPoints(rs.getInt("points"));
                tips.add(tip);
            }

        } catch (SQLException e) {
            System.err.println("Fehler beim Laden der Tipps: " + e.getMessage());
        }
        return tips;
    }

    public Tip getTipForUserAndMatch(int userId, int matchId) {
        String sql = "SELECT * FROM tips WHERE user_id = ? AND match_id = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);
            pstmt.setInt(2, matchId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                Tip tip = new Tip();
                tip.setId(rs.getInt("id"));
                tip.setUserId(rs.getInt("user_id"));
                tip.setMatchId(rs.getInt("match_id"));
                tip.setHomeTip(rs.getInt("home_tip"));
                tip.setAwayTip(rs.getInt("away_tip"));
                tip.setPoints(rs.getInt("points"));
                return tip;
            }

        } catch (SQLException e) {
            System.err.println("Fehler beim Laden des Tipps: " + e.getMessage());
        }
        return null;
    }

    public void updatePointsForMatch(int matchId, int actualHome, int actualAway) {
        String selectSql = "SELECT * FROM tips WHERE match_id = ?";
        String updateSql = "UPDATE tips SET points = ? WHERE id = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement selectStmt = conn.prepareStatement(selectSql);
             PreparedStatement updateStmt = conn.prepareStatement(updateSql)) {

            selectStmt.setInt(1, matchId);
            ResultSet rs = selectStmt.executeQuery();

            while (rs.next()) {
                int tipId = rs.getInt("id");
                int tipHome = rs.getInt("home_tip");
                int tipAway = rs.getInt("away_tip");
                int points = calculatePoints(tipHome, tipAway, actualHome, actualAway);

                updateStmt.setInt(1, points);
                updateStmt.setInt(2, tipId);
                updateStmt.executeUpdate();
            }

            System.out.println("Punkte für Match " + matchId + " wurden aktualisiert.");

        } catch (SQLException e) {
            System.err.println("Fehler beim Aktualisieren der Punkte: " + e.getMessage());
        }
    }

    public int calculatePoints(int tipHome, int tipAway, int actualHome, int actualAway) {
        int diffTip = tipHome - tipAway;
        int diffActual = actualHome - actualAway;

        boolean tendencyCorrect = (diffTip > 0 && diffActual > 0) ||
                                  (diffTip < 0 && diffActual < 0) ||
                                  (diffTip == 0 && diffActual == 0);

        if (!tendencyCorrect) return 0;
        if (tipHome == actualHome && tipAway == actualAway) return 4;
        if (diffTip == diffActual) return 3;

        return 2;
    }
}