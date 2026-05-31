package main;

import db.DatabaseManager;
import model.User;
import service.ImportService;
import service.StandingService;
import service.UserService;
import ui.ConsoleMenu;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║           FIFA WORLD CUP 2026 - TIPPSPIEL                  ║");
        System.out.println("║                    Console Version                         ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        // 1. Datenbank initialisieren
        DatabaseManager dbManager = new DatabaseManager();
        dbManager.initializeDatabase();

        // 2. Daten importieren
        ImportService importService = new ImportService();
        importService.importAll();

        // 3. Gruppentabelle initialisieren
        StandingService standingService = new StandingService();
        standingService.initializeStandingsIfEmpty();

        System.out.println("\nDatenbank und Daten sind bereit!\n");

        // 4. Login / Registrierung
        UserService userService = new UserService();
        User currentUser = loginOrRegister(userService);

        if (currentUser == null) {
            System.out.println("Programm wird beendet.");
            return;
        }

        System.out.println("\nWillkommen, " + currentUser.getUsername() + "!\n");

        // 5. Menü starten mit eingeloggtem Benutzer
        ConsoleMenu menu = new ConsoleMenu(currentUser);
        menu.start();

        System.out.println("\nProgramm wurde beendet.");
    }

    private static User loginOrRegister(UserService userService) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("--- Login / Registrierung ---");
            System.out.println("1. Anmelden");
            System.out.println("2. Registrieren");
            System.out.println("3. Beenden");
            System.out.print("Auswahl: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Benutzername: ");
                    String username = scanner.nextLine();
                    System.out.print("Passwort: ");
                    String password = scanner.nextLine();

                    User user = userService.login(username, password);
                    if (user != null) {
                        return user;
                    } else {
                        System.out.println("Falscher Benutzername oder Passwort!\n");
                    }
                }
                case 2 -> {
                    System.out.print("Gewünschter Benutzername: ");
                    String username = scanner.nextLine();
                    System.out.print("Passwort: ");
                    String password = scanner.nextLine();

                    if (userService.register(username, password)) {
                        System.out.println("Registrierung erfolgreich! Du kannst dich jetzt anmelden.\n");
                    }
                }
                case 3 -> {
                    return null;
                }
                default -> System.out.println("Ungültige Eingabe!\n");
            }
        }
    }
}