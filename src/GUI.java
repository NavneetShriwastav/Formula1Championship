import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class GUI extends JFrame {
    private Formula1ChampionshipManager manager;
    private JTable driverTable;
    private DefaultTableModel tableModel;
    private JTextArea raceDetailsArea;

    public GUI(Formula1ChampionshipManager manager) {
        this.manager = manager;
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Formula 1 Championship Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);

        // Create main panel with border layout
        JPanel mainPanel = new JPanel(new BorderLayout());
        add(mainPanel);

        // Create control panel
        JPanel controlPanel = createControlPanel();
        mainPanel.add(controlPanel, BorderLayout.NORTH);

        // Create table for drivers
        String[] columnNames = {"Position", "Driver", "Team", "Points", "Races", "1st", "2nd", "3rd"};
        tableModel = new DefaultTableModel(columnNames, 0);
        driverTable = new JTable(tableModel);
        driverTable.setAutoCreateRowSorter(true);
        JScrollPane tableScrollPane = new JScrollPane(driverTable);
        mainPanel.add(tableScrollPane, BorderLayout.CENTER);

        // Create race details area
        raceDetailsArea = new JTextArea(10, 50);
        raceDetailsArea.setEditable(false);
        JScrollPane detailsScrollPane = new JScrollPane(raceDetailsArea);
        mainPanel.add(detailsScrollPane, BorderLayout.SOUTH);

        // Load initial data
        refreshDriverTable();
    }

    private JPanel createControlPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        // Sort buttons
        JButton sortPointsDesc = new JButton("Sort by Points (Desc)");
        JButton sortPointsAsc = new JButton("Sort by Points (Asc)");
        JButton sortFirstPositions = new JButton("Sort by 1st Positions");

        // Race generation buttons
        JButton randomRaceBtn = new JButton("Generate Random Race");
        JButton probabilisticRaceBtn = new JButton("Generate Probabilistic Race");

        // Race display buttons
        JButton showAllRacesBtn = new JButton("Show All Races");

        // Search panel
        JPanel searchPanel = new JPanel();
        JTextField searchField = new JTextField(15);
        JButton searchBtn = new JButton("Search Driver Races");

        searchPanel.add(new JLabel("Driver Name:"));
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);

        // Add action listeners
        sortPointsDesc.addActionListener(e -> showDriversSortedByPoints(false));
        sortPointsAsc.addActionListener(e -> showDriversSortedByPoints(true));
        sortFirstPositions.addActionListener(e -> showDriversSortedByFirstPositions());
        randomRaceBtn.addActionListener(e -> generateRandomRace());
        probabilisticRaceBtn.addActionListener(e -> generateProbabilisticRace());
        showAllRacesBtn.addActionListener(e -> showAllRaces());
        searchBtn.addActionListener(e -> searchDriverRaces(searchField.getText()));

        // Add components to panel
        panel.add(sortPointsDesc);
        panel.add(sortPointsAsc);
        panel.add(sortFirstPositions);
        panel.add(randomRaceBtn);
        panel.add(probabilisticRaceBtn);
        panel.add(showAllRacesBtn);
        panel.add(searchPanel);

        return panel;
    }

    private void refreshDriverTable() {
        tableModel.setRowCount(0);
        List<Formula1Driver> drivers = manager.getDriversSortedByPoints(false);

        for (int i = 0; i < drivers.size(); i++) {
            Formula1Driver driver = drivers.get(i);
            tableModel.addRow(new Object[]{
                    i + 1,
                    driver.getName(),
                    driver.getTeam(),
                    driver.getPoints(),
                    driver.getRacesParticipated(),
                    driver.getFirstPositions(),
                    driver.getSecondPositions(),
                    driver.getThirdPositions()
            });
        }
    }

    private void showDriversSortedByPoints(boolean ascending) {
        tableModel.setRowCount(0);
        List<Formula1Driver> drivers = manager.getDriversSortedByPoints(ascending);

        for (int i = 0; i < drivers.size(); i++) {
            Formula1Driver driver = drivers.get(i);
            tableModel.addRow(new Object[]{
                    i + 1,
                    driver.getName(),
                    driver.getTeam(),
                    driver.getPoints(),
                    driver.getRacesParticipated(),
                    driver.getFirstPositions(),
                    driver.getSecondPositions(),
                    driver.getThirdPositions()
            });
        }
    }

    private void showDriversSortedByFirstPositions() {
        tableModel.setRowCount(0);
        List<Formula1Driver> drivers = manager.getDriversSortedByFirstPositions();

        for (int i = 0; i < drivers.size(); i++) {
            Formula1Driver driver = drivers.get(i);
            tableModel.addRow(new Object[]{
                    i + 1,
                    driver.getName(),
                    driver.getTeam(),
                    driver.getPoints(),
                    driver.getRacesParticipated(),
                    driver.getFirstPositions(),
                    driver.getSecondPositions(),
                    driver.getThirdPositions()
            });
        }
    }

    private void generateRandomRace() {
        manager.generateRandomRace();
        refreshDriverTable();
        raceDetailsArea.setText("Random race generated successfully!\n");
        raceDetailsArea.append("Championship standings updated.");
    }

    private void generateProbabilisticRace() {
        manager.generateProbabilisticRace();
        refreshDriverTable();
        raceDetailsArea.setText("Probabilistic race generated successfully!\n");
        raceDetailsArea.append("Championship standings updated.");
    }

    private void showAllRaces() {
        List<Race> races = manager.getRaces();
        races.sort(null); // Sort by date

        StringBuilder sb = new StringBuilder();
        sb.append("=== All Completed Races ===\n");

        for (Race race : races) {
            sb.append("Race Date: ").append(race.getDate()).append("\n");
            sb.append("Results:\n");

            for (var entry : race.getResults().entrySet()) {
                sb.append("  ").append(entry.getValue()).append(". ").append(entry.getKey()).append("\n");
            }
            sb.append("\n");
        }

        raceDetailsArea.setText(sb.toString());
    }

    private void searchDriverRaces(String driverName) {
        if (driverName.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a driver name");
            return;
        }

        List<Race> driverRaces = manager.getRacesForDriver(driverName);

        StringBuilder sb = new StringBuilder();
        sb.append("=== Races for ").append(driverName).append(" ===\n");

        if (driverRaces.isEmpty()) {
            sb.append("No races found for this driver.");
        } else {
            for (Race race : driverRaces) {
                sb.append("Date: ").append(race.getDate()).append(" - ");
                Integer position = race.getDriverPosition(getTeamForDriver(driverName));
                if (position != null) {
                    sb.append("Position: ").append(position).append("\n");
                }
            }
        }

        raceDetailsArea.setText(sb.toString());
    }

    private String getTeamForDriver(String driverName) {
        for (Formula1Driver driver : manager.getDrivers()) {
            if (driver.getName().equalsIgnoreCase(driverName)) {
                return driver.getTeam();
            }
        }
        return null;
    }
}