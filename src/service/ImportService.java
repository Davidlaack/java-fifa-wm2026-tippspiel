package service;

import db.DatabaseManager;

import java.sql.*;

public class ImportService {

    // ===================== ÖFFENTLICHE METHODEN =====================

    public void importBroadcasters() {
        String sql = "INSERT OR IGNORE INTO broadcasters (name, country, description) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            Object[][] broadcasters = {
                {"MagentaTV", "Germany", "Pay-TV (Telekom)"},
                {"ARD/ZDF", "Germany", "Öffentlich-rechtlicher Sender"},
            };

            for (Object[] b : broadcasters) {
                pstmt.setString(1, (String) b[0]);
                pstmt.setString(2, (String) b[1]);
                pstmt.setString(3, (String) b[2]);
                pstmt.executeUpdate();
            }
            System.out.println("Broadcaster importiert.");

        } catch (SQLException e) {
            System.err.println("Fehler beim Import der Broadcaster: " + e.getMessage());
        }
    }

    public void importTeams() {
        String sql = "INSERT OR IGNORE INTO teams (name, code, confederation, region) VALUES (?, ?, ?, ?)";
        Object[][] teams2026 = {
            {"Mexiko", "MEX", "CONCACAF", "Nordamerika"},
            {"Südafrika", "RSA", "CAF", "Afrika"},
            {"Südkorea", "KOR", "AFC", "Asien"},
            {"Tschechien", "CZE", "UEFA", "Europa"},
            {"Kanada", "CAN", "CONCACAF", "Nordamerika"},
            {"Bosnien und Herzegowina", "BIH", "UEFA", "Europa"},
            {"Katar", "QAT", "AFC", "Asien"},
            {"Schweiz", "SUI", "UEFA", "Europa"},
            {"Brasilien", "BRA", "CONMEBOL", "Südamerika"},
            {"Marokko", "MAR", "CAF", "Afrika"},
            {"Haiti", "HAI", "CONCACAF", "Nordamerika"},
            {"Schottland", "SCO", "UEFA", "Europa"},
            {"Vereinigte Staaten", "USA", "CONCACAF", "Nordamerika"},
            {"Paraguay", "PAR", "CONMEBOL", "Südamerika"},
            {"Australien", "AUS", "AFC", "Asien"},
            {"Türkei", "TUR", "UEFA", "Europa"},
            {"Deutschland", "GER", "UEFA", "Europa"},
            {"Curaçao", "CUW", "CONCACAF", "Nordamerika"},
            {"Elfenbeinküste", "CIV", "CAF", "Afrika"},
            {"Ecuador", "ECU", "CONMEBOL", "Südamerika"},
            {"Niederlande", "NED", "UEFA", "Europa"},
            {"Japan", "JPN", "AFC", "Asien"},
            {"Schweden", "SWE", "UEFA", "Europa"},
            {"Tunesien", "TUN", "CAF", "Afrika"},
            {"Belgien", "BEL", "UEFA", "Europa"},
            {"Ägypten", "EGY", "CAF", "Afrika"},
            {"Iran", "IRN", "AFC", "Asien"},
            {"Neuseeland", "NZL", "OFC", "Ozeanien"},
            {"Spanien", "ESP", "UEFA", "Europa"},
            {"Kap Verde", "CPV", "CAF", "Afrika"},
            {"Saudi-Arabien", "KSA", "AFC", "Asien"},
            {"Uruguay", "URU", "CONMEBOL", "Südamerika"},
            {"Frankreich", "FRA", "UEFA", "Europa"},
            {"Senegal", "SEN", "CAF", "Afrika"},
            {"Irak", "IRQ", "AFC", "Asien"},
            {"Norwegen", "NOR", "UEFA", "Europa"},
            {"Argentinien", "ARG", "CONMEBOL", "Südamerika"},
            {"Algerien", "ALG", "CAF", "Afrika"},
            {"Österreich", "AUT", "UEFA", "Europa"},
            {"Jordanien", "JOR", "AFC", "Asien"},
            {"Portugal", "POR", "UEFA", "Europa"},
            {"DR Kongo", "COD", "CAF", "Afrika"},
            {"Usbekistan", "UZB", "AFC", "Asien"},
            {"Kolumbien", "COL", "CONMEBOL", "Südamerika"},
            {"England", "ENG", "UEFA", "Europa"},
            {"Kroatien", "CRO", "UEFA", "Europa"},
            {"Ghana", "GHA", "CAF", "Afrika"},
            {"Panama", "PAN", "CONCACAF", "Nordamerika"}
        };

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            for (Object[] t : teams2026) {
                pstmt.setString(1, (String) t[0]);
                pstmt.setString(2, (String) t[1]);
                pstmt.setString(3, (String) t[2]);
                pstmt.setString(4, (String) t[3]);
                pstmt.executeUpdate();
            }
            System.out.println("Teams der WM 2026 importiert.");

        } catch (SQLException e) {
            System.err.println("Fehler beim Import der Teams: " + e.getMessage());
        }
    }

    public void importStadiums() {
        String sql = "INSERT OR IGNORE INTO stadiums (id, name, city, country, capacity) VALUES (?, ?, ?, ?, ?)";
        Object[][] stadiums2026 = {
            {1, "MetLife Stadium", "New York / New Jersey", "USA", 82500},
            {2, "SoFi Stadium", "Los Angeles", "USA", 70000},
            {3, "AT&T Stadium", "Dallas", "USA", 94000},
            {4, "Levi's Stadium", "San Francisco Bay Area", "USA", 71000},
            {5, "Hard Rock Stadium", "Miami", "USA", 65000},
            {6, "Mercedes-Benz Stadium", "Atlanta", "USA", 75000},
            {7, "NRG Stadium", "Houston", "USA", 72000},
            {8, "Lincoln Financial Field", "Philadelphia", "USA", 69000},
            {9, "GEHA Field at Arrowhead", "Kansas City", "USA", 73000},
            {10, "Lumen Field", "Seattle", "USA", 68740},
            {11, "BC Place", "Vancouver", "Canada", 54500},
            {12, "BMO Field", "Toronto", "Canada", 45000},
            {13, "Estadio Azteca", "Mexico City", "Mexico", 83000},
            {14, "Estadio Akron", "Guadalajara", "Mexico", 48000},
            {15, "Estadio BBVA", "Monterrey", "Mexico", 53500},
            {16, "Gilette Stadium", "Boston", "USA", 65000}
        };

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            for (Object[] s : stadiums2026) {
                pstmt.setInt(1, (int) s[0]);
                pstmt.setString(2, (String) s[1]);
                pstmt.setString(3, (String) s[2]);
                pstmt.setString(4, (String) s[3]);
                pstmt.setInt(5, (int) s[4]);
                pstmt.executeUpdate();
            }
            System.out.println("Stadien der WM 2026 importiert.");

        } catch (SQLException e) {
            System.err.println("Fehler beim Import der Stadien: " + e.getMessage());
        }
    }

    public void importGroups() {
        String sql = "INSERT OR IGNORE INTO groups (name, letter) VALUES (?, ?)";
        Object[][] groups = {
            {"Gruppe A", "A"}, {"Gruppe B", "B"}, {"Gruppe C", "C"}, {"Gruppe D", "D"},
            {"Gruppe E", "E"}, {"Gruppe F", "F"}, {"Gruppe G", "G"}, {"Gruppe H", "H"},
            {"Gruppe I", "I"}, {"Gruppe J", "J"}, {"Gruppe K", "K"}, {"Gruppe L", "L"}
        };

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            for (Object[] g : groups) {
                pstmt.setString(1, (String) g[0]);
                pstmt.setString(2, (String) g[1]);
                pstmt.executeUpdate();
            }
            System.out.println("Gruppen importiert.");

        } catch (SQLException e) {
            System.err.println("Fehler beim Import der Gruppen: " + e.getMessage());
        }
    }

    // ===================== PRIVATE HILFSMETHODEN =====================

    private int getTeamIdByName(String teamName) {
        String sql = "SELECT id FROM teams WHERE name = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, teamName);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) return rs.getInt("id");
        } catch (SQLException e) {}
        return -1;
    }

    private int getStadiumIdByName(String stadiumName) {
        String sql = "SELECT id FROM stadiums WHERE city LIKE ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, "%" + stadiumName + "%");
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) return rs.getInt("id");
        } catch (SQLException ignored) {}
        return 1;
    }

    private void insertMatch(int homeTeamId, int awayTeamId, String date, String time,
                             int groupId, int stadiumId, int broadcasterId) {

        if (homeTeamId == -1 || awayTeamId == -1) return;

        String sql = """
            INSERT OR IGNORE INTO matches
            (home_team_id, away_team_id, match_date, match_time, stage, group_id, stadium_id, status, broadcaster_id)
            VALUES (?, ?, ?, ?, ?, ?, ?, 'upcoming', ?)
        """;

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, homeTeamId);
            pstmt.setInt(2, awayTeamId);
            pstmt.setString(3, date);
            pstmt.setString(4, time);
            pstmt.setString(5, "Group Stage");
            pstmt.setInt(6, groupId);
            pstmt.setInt(7, stadiumId);
            pstmt.setInt(8, broadcasterId);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Fehler beim Einfügen eines Matches");
        }
    }

    // ===================== HAUPTMETHODE =====================

    public void import2026GroupStage() {
        System.out.println("\n=== WM 2026 Gruppenphase wird importiert ===");

        // Gruppe A (groupId = 1)
        insertMatch(getTeamIdByName("Mexiko"), getTeamIdByName("Südafrika"), "2026-06-11", "21:00", 1, getStadiumIdByName("Mexico City"), 2);
        insertMatch(getTeamIdByName("Südkorea"), getTeamIdByName("Tschechien"), "2026-06-12", "04:00", 1, getStadiumIdByName("Guadalajara"), 1);
        insertMatch(getTeamIdByName("Mexiko"), getTeamIdByName("Südkorea"), "2026-06-19", "03:00", 1, getStadiumIdByName("Guadalajara"), 1);
        insertMatch(getTeamIdByName("Südafrika"), getTeamIdByName("Tschechien"), "2026-06-18", "18:00", 1, getStadiumIdByName("Atlanta"), 2);
        insertMatch(getTeamIdByName("Tschechien"), getTeamIdByName("Mexiko"), "2026-06-25", "03:00", 1, getStadiumIdByName("Mexico City"), 2);
        insertMatch(getTeamIdByName("Südafrika"), getTeamIdByName("Südkorea"), "2026-06-25", "03:00", 1, getStadiumIdByName("Monterrey"), 2);

        // Gruppe B (groupId = 2)
        insertMatch(getTeamIdByName("Kanada"), getTeamIdByName("Bosnien und Herzegowina"), "2026-06-12", "21:00", 2, getStadiumIdByName("Toronto"), 2);
        insertMatch(getTeamIdByName("Katar"), getTeamIdByName("Schweiz"), "2026-06-14", "21:00", 2, getStadiumIdByName("San Francisco"), 2);
        insertMatch(getTeamIdByName("Kanada"), getTeamIdByName("Katar"), "2026-06-19", "00:00", 2, getStadiumIdByName("Vancouver"), 2);
        insertMatch(getTeamIdByName("Bosnien und Herzegowina"), getTeamIdByName("Schweiz"), "2026-06-18", "21:00", 2, getStadiumIdByName("Los Angeles"), 1);
        insertMatch(getTeamIdByName("Schweiz"), getTeamIdByName("Kanada"), "2026-06-24", "21:00", 2, getStadiumIdByName("Vancouver"), 2);
        insertMatch(getTeamIdByName("Bosnien und Herzegowina"), getTeamIdByName("Katar"), "2026-06-24", "21:00", 2, getStadiumIdByName("Seattle"), 2);

        // Gruppe C (groupId = 3)
        insertMatch(getTeamIdByName("Brasilien"), getTeamIdByName("Marokko"), "2026-06-14", "00:00", 3, getStadiumIdByName("New York"), 2);
        insertMatch(getTeamIdByName("Haiti"), getTeamIdByName("Schottland"), "2026-06-14", "03:00", 3, getStadiumIdByName("Boston"), 2);
        insertMatch(getTeamIdByName("Brasilien"), getTeamIdByName("Haiti"), "2026-06-20", "02:30", 3, getStadiumIdByName("Philadelphia"), 2);
        insertMatch(getTeamIdByName("Marokko"), getTeamIdByName("Schottland"), "2026-06-20", "00:00", 3, getStadiumIdByName("Boston"), 1);
        insertMatch(getTeamIdByName("Schottland"), getTeamIdByName("Brasilien"), "2026-06-25", "00:00", 3, getStadiumIdByName("Miami"), 1);
        insertMatch(getTeamIdByName("Marokko"), getTeamIdByName("Haiti"), "2026-06-25", "00:00", 3, getStadiumIdByName("Atlanta"), 2);

        // Gruppe D (groupId = 4)
        insertMatch(getTeamIdByName("Vereinigte Staaten"), getTeamIdByName("Paraguay"), "2026-06-13", "03:00", 4, getStadiumIdByName("Los Angeles"), 1);
        insertMatch(getTeamIdByName("Australien"), getTeamIdByName("Türkei"), "2026-06-14", "06:00", 4, getStadiumIdByName("Vancouver"), 1);
        insertMatch(getTeamIdByName("Vereinigte Staaten"), getTeamIdByName("Australien"), "2026-06-19", "21:00", 4, getStadiumIdByName("Seattle"), 2);
        insertMatch(getTeamIdByName("Paraguay"), getTeamIdByName("Türkei"), "2026-06-20", "05:00", 4, getStadiumIdByName("San Francisco"), 1);
        insertMatch(getTeamIdByName("Türkei"), getTeamIdByName("Vereinigte Staaten"), "2026-06-26", "04:00", 4, getStadiumIdByName("Los Angeles"), 1);
        insertMatch(getTeamIdByName("Paraguay"), getTeamIdByName("Australien"), "2026-06-26", "04:00", 4, getStadiumIdByName("San Francisco"), 2);

        // Gruppe E (groupId = 5)
        insertMatch(getTeamIdByName("Deutschland"), getTeamIdByName("Curaçao"), "2026-06-14", "19:00", 5, getStadiumIdByName("Houston"), 2);
        insertMatch(getTeamIdByName("Elfenbeinküste"), getTeamIdByName("Ecuador"), "2026-06-15", "01:00", 5, getStadiumIdByName("Philadelphia"), 2);
        insertMatch(getTeamIdByName("Deutschland"), getTeamIdByName("Elfenbeinküste"), "2026-06-20", "22:00", 5, getStadiumIdByName("Toronto"), 2);
        insertMatch(getTeamIdByName("Ecuador"), getTeamIdByName("Curaçao"), "2026-06-21", "02:00", 5, getStadiumIdByName("Kansas City"), 2);
        insertMatch(getTeamIdByName("Ecuador"), getTeamIdByName("Deutschland"), "2026-06-25", "22:00", 5, getStadiumIdByName("New York"), 2);
        insertMatch(getTeamIdByName("Curaçao"), getTeamIdByName("Elfenbeinküste"), "2026-06-25", "22:00", 5, getStadiumIdByName("Philadelphia"), 2);

        // Gruppe F (groupId = 6)
        insertMatch(getTeamIdByName("Niederlande"), getTeamIdByName("Japan"), "2026-06-14", "22:00", 6, getStadiumIdByName("Dallas"), 1);
        insertMatch(getTeamIdByName("Schweden"), getTeamIdByName("Tunesien"), "2026-06-15", "04:00", 6, getStadiumIdByName("Monterrey"), 1);
        insertMatch(getTeamIdByName("Niederlande"), getTeamIdByName("Schweden"), "2026-06-20", "19:00", 6, getStadiumIdByName("Houston"), 2);
        insertMatch(getTeamIdByName("Tunesien"), getTeamIdByName("Japan"), "2026-06-21", "06:00", 6, getStadiumIdByName("Monterrey"), 1);
        insertMatch(getTeamIdByName("Japan"), getTeamIdByName("Schweden"), "2026-06-26", "01:00", 6, getStadiumIdByName("Dallas"), 2);
        insertMatch(getTeamIdByName("Niederlande"), getTeamIdByName("Tunesien"), "2026-06-26", "01:00", 6, getStadiumIdByName("Kansas City"), 2);

        // Gruppe G (groupId = 7)
        insertMatch(getTeamIdByName("Belgien"), getTeamIdByName("Ägypten"), "2026-06-15", "21:00", 7, getStadiumIdByName("Seattle"), 2);
        insertMatch(getTeamIdByName("Iran"), getTeamIdByName("Neuseeland"), "2026-06-16", "03:00", 7, getStadiumIdByName("Los Angeles"), 2);
        insertMatch(getTeamIdByName("Belgien"), getTeamIdByName("Iran"), "2026-06-21", "21:00", 7, getStadiumIdByName("Los Angeles"), 2);
        insertMatch(getTeamIdByName("Ägypten"), getTeamIdByName("Neuseeland"), "2026-06-22", "03:00", 7, getStadiumIdByName("Vancouver"), 1);
        insertMatch(getTeamIdByName("Neuseeland"), getTeamIdByName("Belgien"), "2026-06-27", "05:00", 7, getStadiumIdByName("Vancouver"), 2);
        insertMatch(getTeamIdByName("Ägypten"), getTeamIdByName("Iran"), "2026-06-27", "05:00", 7, getStadiumIdByName("Seattle"), 2);

        // Gruppe H (groupId = 8)
        insertMatch(getTeamIdByName("Spanien"), getTeamIdByName("Kap Verde"), "2026-06-15", "18:00", 8, getStadiumIdByName("Atlanta"), 2);
        insertMatch(getTeamIdByName("Saudi-Arabien"), getTeamIdByName("Uruguay"), "2026-06-16", "00:00", 8, getStadiumIdByName("Miami"), 2);
        insertMatch(getTeamIdByName("Spanien"), getTeamIdByName("Saudi-Arabien"), "2026-06-21", "18:00", 8, getStadiumIdByName("Atlanta"), 1);
        insertMatch(getTeamIdByName("Uruguay"), getTeamIdByName("Kap Verde"), "2026-06-22", "00:00", 8, getStadiumIdByName("Miami"), 2);
        insertMatch(getTeamIdByName("Kap Verde"), getTeamIdByName("Saudi-Arabien"), "2026-06-27", "02:00", 8, getStadiumIdByName("Houston"), 2);
        insertMatch(getTeamIdByName("Uruguay"), getTeamIdByName("Spanien"), "2026-06-27", "02:00", 8, getStadiumIdByName("Guadalajara"), 2);

        // Gruppe I (groupId = 9)
        insertMatch(getTeamIdByName("Frankreich"), getTeamIdByName("Senegal"), "2026-06-16", "21:00", 9, getStadiumIdByName("New York"), 1);
        insertMatch(getTeamIdByName("Irak"), getTeamIdByName("Norwegen"), "2026-06-17", "00:00", 9, getStadiumIdByName("Boston"), 1);
        insertMatch(getTeamIdByName("Frankreich"), getTeamIdByName("Irak"), "2026-06-22", "23:00", 9, getStadiumIdByName("Philadelphia"), 2);
        insertMatch(getTeamIdByName("Senegal"), getTeamIdByName("Norwegen"), "2026-06-23", "02:00", 9, getStadiumIdByName("New York"), 1);
        insertMatch(getTeamIdByName("Norwegen"), getTeamIdByName("Frankreich"), "2026-06-26", "21:00", 9, getStadiumIdByName("Boston"), 2);
        insertMatch(getTeamIdByName("Senegal"), getTeamIdByName("Irak"), "2026-06-26", "21:00", 9, getStadiumIdByName("Toronto"), 2);

        // Gruppe J (groupId = 10)
        insertMatch(getTeamIdByName("Argentinien"), getTeamIdByName("Algerien"), "2026-06-17", "03:00", 10, getStadiumIdByName("Kansas City"), 2);
        insertMatch(getTeamIdByName("Österreich"), getTeamIdByName("Jordanien"), "2026-06-17", "06:00", 10, getStadiumIdByName("San Francisco"), 2);
        insertMatch(getTeamIdByName("Argentinien"), getTeamIdByName("Österreich"), "2026-06-22", "19:00", 10, getStadiumIdByName("Dallas"), 2);
        insertMatch(getTeamIdByName("Algerien"), getTeamIdByName("Jordanien"), "2026-06-23", "05:00", 10, getStadiumIdByName("San Francisco"), 2);
        insertMatch(getTeamIdByName("Jordanien"), getTeamIdByName("Argentinien"), "2026-06-28", "04:00", 10, getStadiumIdByName("Dallas"), 2);
        insertMatch(getTeamIdByName("Algerien"), getTeamIdByName("Österreich"), "2026-06-28", "04:00", 10, getStadiumIdByName("Kansas City"), 2);

        // Gruppe K (groupId = 11)
        insertMatch(getTeamIdByName("Portugal"), getTeamIdByName("DR Kongo"), "2026-06-17", "19:00", 11, getStadiumIdByName("Houston"), 2);
        insertMatch(getTeamIdByName("Usbekistan"), getTeamIdByName("Kolumbien"), "2026-06-18", "04:00", 11, getStadiumIdByName("Mexico City"), 1);
        insertMatch(getTeamIdByName("Portugal"), getTeamIdByName("Usbekistan"), "2026-06-23", "19:00", 11, getStadiumIdByName("Houston"), 2);
        insertMatch(getTeamIdByName("DR Kongo"), getTeamIdByName("Kolumbien"), "2026-06-24", "04:00", 11, getStadiumIdByName("Guadalajara"), 2);
        insertMatch(getTeamIdByName("Kolumbien"), getTeamIdByName("Portugal"), "2026-06-28", "01:30", 11, getStadiumIdByName("Miami"), 2);
        insertMatch(getTeamIdByName("DR Kongo"), getTeamIdByName("Usbekistan"), "2026-06-28", "01:30", 11, getStadiumIdByName("Atlanta"), 2);

        // Gruppe L (groupId = 12)
        insertMatch(getTeamIdByName("England"), getTeamIdByName("Kroatien"), "2026-06-17", "22:00", 12, getStadiumIdByName("Dallas"), 2);
        insertMatch(getTeamIdByName("Ghana"), getTeamIdByName("Panama"), "2026-06-18", "01:00", 12, getStadiumIdByName("Toronto"), 1);
        insertMatch(getTeamIdByName("England"), getTeamIdByName("Ghana"), "2026-06-23", "22:00", 12, getStadiumIdByName("Boston"), 2);
        insertMatch(getTeamIdByName("Kroatien"), getTeamIdByName("Panama"), "2026-06-24", "01:00", 12, getStadiumIdByName("Toronto"), 1);
        insertMatch(getTeamIdByName("Panama"), getTeamIdByName("England"), "2026-06-27", "23:00", 12, getStadiumIdByName("New York"), 2);
        insertMatch(getTeamIdByName("Kroatien"), getTeamIdByName("Ghana"), "2026-06-27", "23:00", 12, getStadiumIdByName("Philadelphia"), 2);

        System.out.println("WM 2026 Gruppenphase erfolgreich importiert!");
    }

    public void importAll() {
        importBroadcasters();
        importTeams();
        importStadiums();
        importGroups();
        import2026GroupStage();
        System.out.println("\nAlle Daten wurden erfolgreich importiert!");
    }
}