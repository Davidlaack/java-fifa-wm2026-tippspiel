package db;

import java.sql.*;

public class DatabaseManager {

    private static final String DB_URL = "jdbc:sqlite:worldcup2026.db";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    public void initializeDatabase() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {


            // ===================== TABELLE: broadcasters =====================
            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS broadcasters (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    name TEXT NOT NULL,
                    country TEXT,
                    description TEXT
                )
            """);

            // ===================== TABELLE: teams =====================
            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS teams (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    name TEXT NOT NULL,
                    code TEXT,
                    confederation TEXT,
                    region TEXT
                )
            """);

            // ===================== TABELLE: stadiums =====================
            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS stadiums (
                    id INTEGER PRIMARY KEY,
                    name TEXT NOT NULL,
                    city TEXT,
                    country TEXT,
                    capacity INTEGER
                )
            """);

            // ===================== TABELLE: groups =====================
            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS groups (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    name TEXT NOT NULL,
                    letter TEXT NOT NULL UNIQUE
                )
            """);

            // ===================== TABELLE: matches (KORRIGIERT) =====================
            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS matches (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    home_team_id INTEGER NOT NULL,
                    away_team_id INTEGER NOT NULL,
                    match_date TEXT,
                    match_time TEXT,
                    stage TEXT,
                    group_id INTEGER,
                    stadium_id INTEGER NOT NULL,           -- ← jetzt NOT NULL
                    status TEXT DEFAULT 'upcoming',
                    broadcaster_id INTEGER NOT NULL,       -- ← jetzt NOT NULL
                    home_score INTEGER,
                    away_score INTEGER,
                    UNIQUE(home_team_id, away_team_id, match_date),
                    FOREIGN KEY (home_team_id) REFERENCES teams(id),
                    FOREIGN KEY (away_team_id) REFERENCES teams(id),
                    FOREIGN KEY (stadium_id) REFERENCES stadiums(id),
                    FOREIGN KEY (broadcaster_id) REFERENCES broadcasters(id),
                    FOREIGN KEY (group_id) REFERENCES groups(id)
                )
            """);

         // ===================== TABELLE: tips =====================
            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS tips (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    user_id INTEGER NOT NULL,
                    match_id INTEGER NOT NULL,
                    home_tip INTEGER NOT NULL,
                    away_tip INTEGER NOT NULL,
                    points INTEGER DEFAULT 0,
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    UNIQUE(user_id, match_id),
                    FOREIGN KEY (match_id) REFERENCES matches(id)
                )
            """);

            // ===================== TABELLE: users =====================
            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS users (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    username TEXT NOT NULL UNIQUE,
                    password TEXT NOT NULL,
                    total_points INTEGER DEFAULT 0
                )
            """);
         // ===================== TABELLE: standings =====================
            stmt.executeUpdate("""
            CREATE TABLE IF NOT EXISTS standings (
            	    id INTEGER PRIMARY KEY AUTOINCREMENT,
            	    group_id INTEGER NOT NULL,
            	    team_id INTEGER NOT NULL,
            	    played INTEGER DEFAULT 0,           -- Spiele gespielt
            	    wins INTEGER DEFAULT 0,             -- Siege
            	    draws INTEGER DEFAULT 0,            -- Unentschieden
            	    losses INTEGER DEFAULT 0,           -- Niederlagen
            	    goals_for INTEGER DEFAULT 0,        -- Tore geschossen
            	    goals_against INTEGER DEFAULT 0,    -- Tore kassiert
            	    points INTEGER DEFAULT 0,           -- Punkte
            	    UNIQUE(group_id, team_id),          -- Ein Team darf pro Gruppe nur einmal vorkommen
            	    FOREIGN KEY (group_id) REFERENCES groups(id),
            	    FOREIGN KEY (team_id) REFERENCES teams(id)
            	)
            """);

            // --- ALTER TABLE für bestehende Datenbanken (falls schon erstellt) ---
            try { stmt.executeUpdate("ALTER TABLE matches ADD COLUMN group_id INTEGER"); } catch (SQLException ignored) {}
            
            // Neue Spalten mit NOT NULL nachrüsten (nur bei alten DBs relevant)
            try { stmt.executeUpdate("ALTER TABLE matches ADD COLUMN stadium_id INTEGER NOT NULL DEFAULT 1"); } catch (SQLException ignored) {}
            try { stmt.executeUpdate("ALTER TABLE matches ADD COLUMN broadcaster_id INTEGER NOT NULL DEFAULT 1"); } catch (SQLException ignored) {}

            System.out.println("Datenbankstruktur erfolgreich initialisiert.");

        } catch (SQLException e) {
            System.err.println("Fehler bei der Datenbankinitialisierung: " + e.getMessage());
        }
    }
}