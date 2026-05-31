package service;

import db.DatabaseManager;

import java.sql.*;

public class TeamService {

    /**
     * Gibt den Team-Namen anhand der ID zurück
     */
    public String getTeamNameById(int teamId) {
        String sql = "SELECT name FROM teams WHERE id = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, teamId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getString("name");
            }

        } catch (SQLException e) {
            System.err.println("Fehler beim Laden des Team-Namens: " + e.getMessage());
        }
        return "Unbekannt";
    }

    /**
     * Gibt den Team-Code (z.B. "GER", "BRA") zurück
     */
    public String getTeamCodeById(int teamId) {
        String sql = "SELECT code FROM teams WHERE id = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, teamId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getString("code");
            }

        } catch (SQLException e) {
            System.err.println("Fehler: " + e.getMessage());
        }
        return "???";
    }
    
    /**
     * Gibt Name, Stadt und Land des Stadions formatiert zurück
     */
    public String getStadiumInfoById(int stadiumId) {
        String sql = "SELECT name, city, country FROM stadiums WHERE id = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, stadiumId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                String name = rs.getString("name");
                String city = rs.getString("city");
                String country = rs.getString("country");
                return name + " (" + city + ", " + country + ")";
            }
        } catch (SQLException e) {
            System.err.println("Fehler beim Laden des Stadion-Infos: " + e.getMessage());
        }
        return "Unbekanntes Stadion";
    }
}