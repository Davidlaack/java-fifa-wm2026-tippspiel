package model;

public class Team {
    private int id;
    private String name;
    private String code;
    private String confederation;
    private String region;

    public Team() {}

    public Team(int id, String name, String code, String confederation, String region) {
        this.id = id;
        this.name = name;
        this.code = code;
        this.confederation = confederation;
        this.region = region;
    }

    // Getter & Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getConfederation() { return confederation; }
    public void setConfederation(String confederation) { this.confederation = confederation; }

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }

    @Override
    public String toString() {
        return name + " (" + code + ")";
    }
}