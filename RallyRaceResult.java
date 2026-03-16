import java.util.HashMap;
import java.util.Map;

public class RallyRaceResult implements RaceResult {

    private String raceName;
    private Map<Driver, Integer> results = new HashMap<>();

    public RallyRaceResult(String raceName) {
        this.raceName = raceName;
    }

    @Override
    public void recordResult(Driver driver, int position) {

        int points = 0;

        if (position == 1) points = 25;
        else if (position == 2) points = 18;
        else if (position == 3) points = 15;
        else if (position == 4) points = 12;

        driver.addPoints(points);
        results.put(driver, points);
    }

    @Override
    public Map<Driver, Integer> getResults() {
        return results;
    }

    @Override
    public String getRaceName() {
        return raceName;
    }
}