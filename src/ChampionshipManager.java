import java.io.IOException;
import java.util.List;

public interface ChampionshipManager {
    void createDriver(String name, String location, String team);
    void deleteDriver(String team);
    void changeDriver(String team, String newDriverName);
    void displayDriverStatistics(String team);
    void displayDriverTable();
    void addRace(String date, List<String> positions);
    void saveData() throws IOException;
    void loadData() throws IOException, ClassNotFoundException;
    List<Formula1Driver> getDrivers();
    List<Race> getRaces();
}