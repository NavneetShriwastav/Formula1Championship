import java.io.*;
import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Formula1ChampionshipManager implements ChampionshipManager {
    private List<Formula1Driver> drivers;
    private List<Race> races;
    private static final String DATA_FILE = "data/championship_data.ser";

    public Formula1ChampionshipManager() {
        drivers = new ArrayList<>();
        races = new ArrayList<>();
        ensureDataDirectory();
    }

    private void ensureDataDirectory() {
        File dataDir = new File("data");
        if (!dataDir.exists()) {
            dataDir.mkdirs();
        }
    }

    @Override
    public void createDriver(String name, String location, String team) {
        // Check if team already exists
        for (Formula1Driver driver : drivers) {
            if (driver.getTeam().equalsIgnoreCase(team)) {
                System.out.println("Team " + team + " already exists!");
                return;
            }
        }
        
        Formula1Driver newDriver = new Formula1Driver(name, location, team);
        drivers.add(newDriver);
        System.out.println("Driver " + name + " created for team " + team);
    }

    @Override
    public void deleteDriver(String team) {
        Iterator<Formula1Driver> iterator = drivers.iterator();
        while (iterator.hasNext()) {
            Formula1Driver driver = iterator.next();
            if (driver.getTeam().equalsIgnoreCase(team)) {
                iterator.remove();
                System.out.println("Driver and team " + team + " deleted successfully.");
                return;
            }
        }
        System.out.println("Team " + team + " not found!");
    }

    @Override
    public void changeDriver(String team, String newDriverName) {
        for (Formula1Driver driver : drivers) {
            if (driver.getTeam().equalsIgnoreCase(team)) {
                String oldName = driver.getName();
                driver.setName(newDriverName);
                System.out.println("Driver for team " + team + " changed from " + oldName + " to " + newDriverName);
                return;
            }
        }
        System.out.println("Team " + team + " not found!");
    }

    @Override
    public void displayDriverStatistics(String team) {
        for (Formula1Driver driver : drivers) {
            if (driver.getTeam().equalsIgnoreCase(team)) {
                System.out.println("\n=== Statistics for " + driver.getName() + " (" + team + ") ===");
                System.out.println("Location: " + driver.getLocation());
                System.out.println("Total Points: " + driver.getPoints());
                System.out.println("Races Participated: " + driver.getRacesParticipated());
                System.out.println("1st Positions: " + driver.getFirstPositions());
                System.out.println("2nd Positions: " + driver.getSecondPositions());
                System.out.println("3rd Positions: " + driver.getThirdPositions());
                return;
            }
        }
        System.out.println("Team " + team + " not found!");
    }

    @Override
    public void displayDriverTable() {
        // Sort drivers by points (descending), then by 1st positions (descending)
        List<Formula1Driver> sortedDrivers = new ArrayList<>(drivers);
        sortedDrivers.sort((d1, d2) -> {
            if (d2.getPoints() != d1.getPoints()) {
                return Integer.compare(d2.getPoints(), d1.getPoints());
            }
            return Integer.compare(d2.getFirstPositions(), d1.getFirstPositions());
        });

        System.out.println("\n=== Formula 1 Championship Standings ===");
        System.out.printf("%-20s %-15s %-10s %-8s %-6s %-6s %-6s%n", 
                         "Driver", "Team", "Points", "Races", "1st", "2nd", "3rd");
        System.out.println("=".repeat(80));

        for (int i = 0; i < sortedDrivers.size(); i++) {
            Formula1Driver driver = sortedDrivers.get(i);
            System.out.printf("%-20s %-15s %-10d %-8d %-6d %-6d %-6d%n",
                    driver.getName(),
                    driver.getTeam(),
                    driver.getPoints(),
                    driver.getRacesParticipated(),
                    driver.getFirstPositions(),
                    driver.getSecondPositions(),
                    driver.getThirdPositions());
        }
    }

    @Override
    public void addRace(String date, List<String> positions) {
        Race race = new Race(date);
        
        for (int i = 0; i < positions.size(); i++) {
            String team = positions.get(i);
            int position = i + 1;
            race.addResult(team, position);
            
            // Update driver statistics
            for (Formula1Driver driver : drivers) {
                if (driver.getTeam().equalsIgnoreCase(team)) {
                    driver.updateStatistics(position);
                    break;
                }
            }
        }
        
        races.add(race);
        System.out.println("Race on " + date + " added successfully with " + positions.size() + " participants.");
    }

    @Override
    public void saveData() throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(drivers);
            oos.writeObject(races);
            System.out.println("Data saved successfully to " + DATA_FILE);
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public void loadData() throws IOException, ClassNotFoundException {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            System.out.println("No saved data found. Starting with empty championship.");
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            drivers = (List<Formula1Driver>) ois.readObject();
            races = (List<Race>) ois.readObject();
            System.out.println("Data loaded successfully from " + DATA_FILE);
        }
    }

    @Override
    public List<Formula1Driver> getDrivers() {
        return drivers;
    }

    @Override
    public List<Race> getRaces() {
        return races;
    }

    // Additional helper methods for GUI
    public List<Formula1Driver> getDriversSortedByPoints(boolean ascending) {
        List<Formula1Driver> sorted = new ArrayList<>(drivers);
        if (ascending) {
            sorted.sort((d1, d2) -> Integer.compare(d1.getPoints(), d2.getPoints()));
        } else {
            sorted.sort((d1, d2) -> Integer.compare(d2.getPoints(), d1.getPoints()));
        }
        return sorted;
    }

    public List<Formula1Driver> getDriversSortedByFirstPositions() {
        List<Formula1Driver> sorted = new ArrayList<>(drivers);
        sorted.sort((d1, d2) -> Integer.compare(d2.getFirstPositions(), d1.getFirstPositions()));
        return sorted;
    }

    public void generateRandomRace() {
        if (drivers.isEmpty()) {
            System.out.println("No drivers available to generate a race!");
            return;
        }

        String date = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        List<String> teamList = new ArrayList<>();
        for (Formula1Driver driver : drivers) {
            teamList.add(driver.getTeam());
        }

        Collections.shuffle(teamList);
        addRace(date, teamList);
    }

    public void generateProbabilisticRace() {
        if (drivers.isEmpty()) {
            System.out.println("No drivers available to generate a race!");
            return;
        }

        String date = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        
        // Create starting grid (random order)
        List<Formula1Driver> startingGrid = new ArrayList<>(drivers);
        Collections.shuffle(startingGrid);

        // Probabilistic race results
        List<String> finalPositions = new ArrayList<>();
        Random random = new Random();
        
        // Determine winner based on starting position probabilities
        int winnerIndex = -1;
        double rand = random.nextDouble();
        
        if (rand < 0.4 && startingGrid.size() >= 1) {
            winnerIndex = 0;
        } else if (rand < 0.7 && startingGrid.size() >= 2) {
            winnerIndex = 1;
        } else if (rand < 0.8 && startingGrid.size() >= 3) {
            winnerIndex = 2;
        } else if (rand < 0.9 && startingGrid.size() >= 4) {
            winnerIndex = 3;
        } else {
            // Random winner from positions 4-8 (2% each)
            for (int i = 4; i < Math.min(9, startingGrid.size()); i++) {
                if (random.nextDouble() < 0.02) {
                    winnerIndex = i;
                    break;
                }
            }
        }

        // If no winner found probabilistically, pick random
        if (winnerIndex == -1) {
            winnerIndex = random.nextInt(Math.min(9, startingGrid.size()));
        }

        // Add winner first
        finalPositions.add(startingGrid.get(winnerIndex).getTeam());
        
        // Add remaining drivers in random order
        for (int i = 0; i < startingGrid.size(); i++) {
            if (i != winnerIndex) {
                finalPositions.add(startingGrid.get(i).getTeam());
            }
        }

        addRace(date, finalPositions);
    }

    public List<Race> getRacesForDriver(String driverName) {
        List<Race> driverRaces = new ArrayList<>();
        String team = null;
        
        // Find team for driver
        for (Formula1Driver driver : drivers) {
            if (driver.getName().equalsIgnoreCase(driverName)) {
                team = driver.getTeam();
                break;
            }
        }
        
        if (team == null) {
            return driverRaces;
        }
        
        // Find races where this driver participated
        for (Race race : races) {
            if (race.getResults().containsKey(team)) {
                driverRaces.add(race);
            }
        }
        
        Collections.sort(driverRaces);
        return driverRaces;
    }
}