package model;

public class User {
    private int id;
    private String username;
    private String password;
    private int totalPoints;

    public User() {}

    public User(int id, String username, String password, int totalPoints) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.totalPoints = totalPoints;
    }

    // Getter & Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public int getTotalPoints() { return totalPoints; }
    public void setTotalPoints(int totalPoints) { this.totalPoints = totalPoints; }

    @Override
    public String toString() {
        return username + " (" + totalPoints + " Punkte)";
    }
}