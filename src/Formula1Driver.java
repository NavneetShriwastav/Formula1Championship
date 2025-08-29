import java.io.Serializable;

public class Formula1Driver extends Driver implements Serializable {
    private int[] positions; // positions[0] = 1st places, positions[1] = 2nd places, etc.

    public Formula1Driver(String name, String location, String team) {
        super(name, location, team);
        this.positions = new int[10]; // Track positions 1-10
    }

    @Override
    public void updateStatistics(int position) {
        if (position >= 1 && position <= 10) {
            positions[position - 1]++;
            racesParticipated++;
            
            // Update points based on position
            int[] pointsSystem = {25, 18, 15, 12, 10, 8, 6, 4, 2, 1};
            points += pointsSystem[position - 1];
        }
    }

    public int getFirstPositions() { return positions[0]; }
    public int getSecondPositions() { return positions[1]; }
    public int getThirdPositions() { return positions[2]; }
    public int[] getPositions() { return positions; }

    public void setPositions(int[] positions) {
        this.positions = positions;
    }

    @Override
    public String toString() {
        return String.format("%s (Team: %s) - Points: %d, Races: %d, 1st: %d, 2nd: %d, 3rd: %d",
                name, team, points, racesParticipated, positions[0], positions[1], positions[2]);
    }
}