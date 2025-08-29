import java.io.Serializable;

public abstract class Driver implements Serializable {
    protected String name;
    protected String location;
    protected String team;
    protected int points;
    protected int racesParticipated;

    public Driver(String name, String location, String team) {
        this.name = name;
        this.location = location;
        this.team = team;
        this.points = 0;
        this.racesParticipated = 0;
    }

    // Getters and setters
    public String getName() { return name; }
    public String getLocation() { return location; }
    public String getTeam() { return team; }
    public int getPoints() { return points; }
    public int getRacesParticipated() { return racesParticipated; }

    public void setName(String name) { this.name = name; }
    public void setLocation(String location) { this.location = location; }
    public void setTeam(String team) { this.team = team; }
    public void setPoints(int points) { this.points = points; }
    public void setRacesParticipated(int racesParticipated) { this.racesParticipated = racesParticipated; }

    public abstract void updateStatistics(int position);
}