package ui;

import model.Match;
import model.Standing;
import model.Tip;
import model.User;
import service.MatchService;
import service.StandingService;
import service.TipService;
import service.TeamService;

import java.util.List;
import java.util.Scanner;

public class ConsoleMenu {

    private final Scanner scanner = new Scanner(System.in);
    private final MatchService matchService = new MatchService();
    private final TipService tipService = new TipService();
    private final TeamService teamService = new TeamService();
    private final StandingService standingService = new StandingService();
    private final User currentUser;

    public ConsoleMenu(User user) {
        this.currentUser = user;
    }

    public void start() {
        System.out.println("\n=== FIFA World Cup 2026 - Tippspiel ===");
        System.out.println("Eingeloggt als: " + currentUser.getUsername() + "\n");

        while (true) {
            System.out.println("\n--- Hauptmenü ---");
            System.out.println("1. Anstehende Spiele anzeigen");
            System.out.println("2. Tipp abgeben / ändern");
            System.out.println("3. Meine Tipps anzeigen");
            System.out.println("4. Ergebnis eines Spiels eintragen (Simulation)");
            System.out.println("5. Gruppentabelle anzeigen");
            System.out.println("6. Beenden");
            System.out.print("Auswahl: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> showUpcomingMatches();
                case 2 -> placeOrUpdateTip();
                case 3 -> showMyTips();
                case 4 -> enterMatchResult();
                case 5 -> showGroupStandings();
                case 6 -> {
                    System.out.println("Tschüss!");
                    return;
                }
                default -> System.out.println("Ungültige Eingabe!");
            }
        }
    }

    private void showUpcomingMatches() {
        List<Match> matches = matchService.getUpcomingMatches();
        if (matches.isEmpty()) {
            System.out.println("Keine anstehenden Spiele gefunden.");
            return;
        }

        System.out.println("\n╔═════════════════════════════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                                      ANSTEHENDE SPIELE - FIFA WM 2026                                   ║");
        System.out.println("╠═════════════════════════════════════════════════════════════════════════════════════════════════════════╣");
        System.out.println("║  ID │ Heimteam                    vs Auswärtsteam                │ Phase        │ Datum/Uhrzeit      │ Dein Tipp ║");
        System.out.println("╠═════════════════════════════════════════════════════════════════════════════════════════════════════════╣");

        for (Match m : matches) {
            Tip userTip = tipService.getTipForUserAndMatch(currentUser.getId(), m.getId());
            String tipText = (userTip != null) ? userTip.getHomeTip() + ":" + userTip.getAwayTip() : "-";

            System.out.printf("║ %3d │ %-23s vs %-23s │ %-12s │ %-17s │ %-9s ║%n",
                    m.getId(),
                    m.getHomeTeamName(),
                    m.getAwayTeamName(),
                    m.getStage(),
                    m.getMatchDate() + (m.getMatchTime() != null ? " " + m.getMatchTime() : ""),
                    tipText);
        }

        System.out.println("╚═════════════════════════════════════════════════════════════════════════════════════════════════════════╝");
    }

    private void placeOrUpdateTip() {
        System.out.print("\nMatch-ID eingeben: ");
        int matchId = scanner.nextInt();

        Match match = matchService.getMatchById(matchId);
        if (match == null) {
            System.out.println("Spiel nicht gefunden!");
            return;
        }

        String stadiumName = teamService.getStadiumInfoById(match.getStadiumId());

        System.out.println("\nSpiel: " + match.getHomeTeamName() + " vs " + match.getAwayTeamName());
        System.out.println("Datum: " + match.getMatchDate() + (match.getMatchTime() != null ? " " + match.getMatchTime() : ""));
        System.out.println("Ort: " + stadiumName);

        System.out.print("\nDein Tipp - Heim Tore: ");
        int homeTip = scanner.nextInt();
        System.out.print("Dein Tipp - Auswärts Tore: ");
        int awayTip = scanner.nextInt();

        boolean success = tipService.placeOrUpdateTip(currentUser.getId(), matchId, homeTip, awayTip);

        if (success) {
            System.out.println("\nTipp erfolgreich gespeichert!");
            System.out.println("   " + match.getHomeTeamName() + " " + homeTip + " : " + awayTip + " " + match.getAwayTeamName());
        } else {
            System.out.println("Fehler beim Speichern des Tipps.");
        }
    }

    private void showMyTips() {
        List<Tip> tips = tipService.getTipsByUser(currentUser.getId());
        if (tips.isEmpty()) {
            System.out.println("\nDu hast noch keine Tipps abgegeben.");
            return;
        }

        int totalPoints = 0;

        System.out.println("\n╔════════════════════════════════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                                              DEINE TIPPS                                                   ║");
        System.out.println("╠════════════════════════════════════════════════════════════════════════════════════════════════════════════╣");
        System.out.println("║ Match                                      │ Dein Tipp │ Ergebnis    │ Punkte ║");
        System.out.println("╠════════════════════════════════════════════════════════════════════════════════════════════════════════════╣");

        for (Tip t : tips) {
            Match match = matchService.getMatchById(t.getMatchId());
            if (match == null) continue;

            String matchInfo = match.getHomeTeamName() + " vs " + match.getAwayTeamName();
            String tipText = t.getHomeTip() + ":" + t.getAwayTip();

            String resultText = (match.getHomeScore() != null && match.getAwayScore() != null)
                    ? match.getHomeScore() + ":" + match.getAwayScore()
                    : "-";

            System.out.printf("║ %-42s │ %-9s │ %-11s │ %6d ║%n",
                    matchInfo,
                    tipText,
                    resultText,
                    t.getPoints());

            totalPoints += t.getPoints();
        }

        System.out.println("╠════════════════════════════════════════════════════════════════════════════════════════════════════════════╣");
        System.out.printf("║ %-65s │ Gesamt: %6d Punkte ║%n", "", totalPoints);
        System.out.println("╚════════════════════════════════════════════════════════════════════════════════════════════════════════════╝");
    }

    private void enterMatchResult() {
        System.out.print("\nMatch-ID eingeben: ");
        int matchId = scanner.nextInt();
        System.out.print("Heim-Tore (tatsächliches Ergebnis): ");
        int homeScore = scanner.nextInt();
        System.out.print("Auswärts-Tore (tatsächliches Ergebnis): ");
        int awayScore = scanner.nextInt();

        boolean success = matchService.updateMatchResult(matchId, homeScore, awayScore);

        if (success) {
            System.out.println("Ergebnis gespeichert und Punkte aktualisiert.");
        } else {
            System.out.println("Fehler beim Speichern des Ergebnisses.");
        }
    }

    private void showGroupStandings() {
        System.out.print("\nGruppe eingeben (A - L): ");
        String letter = scanner.nextLine().toUpperCase().trim();

        if (letter.length() != 1 || letter.charAt(0) < 'A' || letter.charAt(0) > 'L') {
            System.out.println("Ungültige Gruppe! Bitte A bis L eingeben.");
            return;
        }

        int groupId = letter.charAt(0) - 'A' + 1;

        List<Standing> standings = standingService.getStandingsByGroup(groupId);

        if (standings.isEmpty()) {
            System.out.println("\nFür diese Gruppe wurden noch keine Ergebnisse eingetragen.");
            return;
        }

        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.printf("║                    GRUPPE %s - TABELLE                      ║%n", letter);
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.println("║ Pos │ Team                        │ Sp. │ S │ U │ N │ Tore  │ Pkt ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");

        int pos = 1;
        for (Standing s : standings) {
            System.out.printf("║ %3d │ %-25s │ %3d │ %1d │ %1d │ %1d │ %2d:%-2d │ %3d ║%n",
                    pos++,
                    s.getTeamName(),
                    s.getPlayed(),
                    s.getWins(),
                    s.getDraws(),
                    s.getLosses(),
                    s.getGoalsFor(),
                    s.getGoalsAgainst(),
                    s.getPoints());
        }

        System.out.println("╚════════════════════════════════════════════════════════════╝");
    }
}