import java.io.Serializable;
import java.util.*;

public class Race implements Serializable, Comparable<Race> {
    private String date;
    private Map<String, Integer> results; // Driver team -> position

    public Race(String date) {
        this.date = date;
        this.results = new HashMap<>();
    }

    public void addResult(String team, int position) {
        results.put(team, position);
    }

    public String getDate() { return date; }
    public Map<String, Integer> getResults() { return results; }

    public Integer getDriverPosition(String team) {
        return results.get(team);
    }

    @Override
    public int compareTo(Race other) {
        return this.date.compareTo(other.date);
    }

    @Override
    public String toString() {
        return "Race on " + date + " with " + results.size() + " participants";
    }
}