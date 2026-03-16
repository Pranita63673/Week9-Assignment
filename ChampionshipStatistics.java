import java.util.HashMap;
import java.util.Map;

public class ChampionshipStatistics {

    public static double averagePointsPerDriver(ChampionshipManager manager) {

        int total = manager.getTotalPoints();
        int drivers = manager.getDrivers().size();

        if (drivers == 0) return 0;

        return (double) total / drivers;
    }

    public static String mostSuccessfulCountry(ChampionshipManager manager) {

        Map<String, Integer> countryPoints = new HashMap<>();

        for (Driver d : manager.getDrivers()) {

            countryPoints.put(
                d.getCountry(),
                countryPoints.getOrDefault(d.getCountry(), 0) + d.getTotalPoints()
            );
        }

        String bestCountry = "";
        int max = 0;

        for (String country : countryPoints.keySet()) {

            if (countryPoints.get(country) > max) {
                max = countryPoints.get(country);
                bestCountry = country;
            }
        }

        return bestCountry;
    }

    public static int totalRacesHeld(ChampionshipManager manager) {
        return manager.getRaces().size();
    }
}