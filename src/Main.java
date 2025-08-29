import java.io.IOException;
import java.util.*;

public class Main {
    private static Formula1ChampionshipManager manager;
    private static Scanner scanner;

    public static void main(String[] args) {
        manager = new Formula1ChampionshipManager();
        scanner = new Scanner(System.in);

        try {
            manager.loadData();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }

        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1 -> createDriver();
                case 2 -> deleteDriver();
                case 3 -> changeDriver();
                case 4 -> displayDriverStatistics();
                case 5 -> manager.displayDriverTable();
                case 6 -> addRace();
                case 7 -> saveData();
                case 8 -> launchGUI();
                case 9 -> running = false;
                default -> System.out.println("Invalid choice! Please try again.");
            }
        }

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n=== Formula 1 Championship Manager ===");
        System.out.println("1. Create a new driver");
        System.out.println("2. Delete a driver and team");
        System.out.println("3. Change driver for a team");
        System.out.println("4. Display driver statistics");
        System.out.println("5. Display championship table");
        System.out.println("6. Add a completed race");
        System.out.println("7. Save data");
        System.out.println("8. Launch GUI");
        System.out.println("9. Exit");
        System.out.println("======================================");
    }

    private static void createDriver() {
        System.out.print("Enter driver name: ");
        String name = scanner.nextLine();
        System.out.print("Enter driver location: ");
        String location = scanner.nextLine();
        System.out.print("Enter team name: ");
        String team = scanner.nextLine();

        manager.createDriver(name, location, team);
    }

    private static void deleteDriver() {
        System.out.print("Enter team name to delete: ");
        String team = scanner.nextLine();
        manager.deleteDriver(team);
    }

    private static void changeDriver() {
        System.out.print("Enter team name: ");
        String team = scanner.nextLine();
        System.out.print("Enter new driver name: ");
        String newDriver = scanner.nextLine();

        manager.changeDriver(team, newDriver);
    }

    private static void displayDriverStatistics() {
        System.out.print("Enter team name: ");
        String team = scanner.nextLine();
        manager.displayDriverStatistics(team);
    }

    private static void addRace() {
        System.out.print("Enter race date (YYYY-MM-DD): ");
        String date = scanner.nextLine();

        System.out.println("Enter team names in finishing order (enter 'done' to finish):");
        List<String> positions = new ArrayList<>();

        while (true) {
            System.out.print("Position " + (positions.size() + 1) + ": ");
            String team = scanner.nextLine();

            if (team.equalsIgnoreCase("done") || positions.size() >= manager.getDrivers().size()) {
                break;
            }

            positions.add(team);
        }

        manager.addRace(date, positions);
    }

    private static void saveData() {
        try {
            manager.saveData();
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    private static void launchGUI() {
        System.out.println("Launching GUI...");

        // Run GUI on Event Dispatch Thread
        javax.swing.SwingUtilities.invokeLater(() -> {
            GUI gui = new GUI(manager);
            gui.setVisible(true);
        });
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }
}