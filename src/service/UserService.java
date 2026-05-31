package service;

import db.DatabaseManager;
import model.User;

import java.sql.*;

public class UserService {

    /**
     * Registriert einen neuen Benutzer
     */
    public boolean register(String username, String password) {
        String sql = "INSERT INTO users (username, password) VALUES (?, ?)";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            pstmt.setString(2, password);
            pstmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            if (e.getMessage().contains("UNIQUE")) {
                System.out.println("Benutzername bereits vergeben!");
            } else {
                System.err.println("Fehler bei der Registrierung: " + e.getMessage());
            }
            return false;
        }
    }

    /**
     * Loggt einen Benutzer ein (gibt User-Objekt zurück oder null)
     */
    public User login(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setTotalPoints(rs.getInt("total_points"));
                return user;
            }

        } catch (SQLException e) {
            System.err.println("Fehler beim Login: " + e.getMessage());
        }
        return null;
    }

    /**
     * Lädt einen Benutzer anhand der ID
     */
    public User getUserById(int userId) {
        String sql = "SELECT * FROM users WHERE id = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setTotalPoints(rs.getInt("total_points"));
                return user;
            }

        } catch (SQLException e) {
            System.err.println("Fehler beim Laden des Benutzers: " + e.getMessage());
        }
        return null;
    }

    /**
     * Aktualisiert die Gesamtpunkte eines Benutzers
     */
    public void updateUserPoints(int userId, int newTotalPoints) {
        String sql = "UPDATE users SET total_points = ? WHERE id = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, newTotalPoints);
            pstmt.setInt(2, userId);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Fehler beim Aktualisieren der Punkte: " + e.getMessage());
        }
    }
}