package f1game.gamemodes;

import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Statistics spravuje ukladanie a načítavanie najlepších časov na tratiach.
 */

public class Statistics {
    private static final Logger LOGGER = Logger.getLogger(Statistics.class.getName());

    private final Map<String, Double> bestLapTimes = new HashMap<>();
    private static final String SAVE_FILE = "statistics.txt";

    public Statistics() {
        loadStatistics();
    }

    // Aktualizuj najlepší čas na trati
    public void updateBestTime(String trackName, double time) {
        if (!bestLapTimes.containsKey(trackName) || time < bestLapTimes.get(trackName)) {
            bestLapTimes.put(trackName, time);
            LOGGER.log(Level.INFO, "Updated best time for track {0}: {1} seconds", new Object[]{trackName, time});
            saveStatistics();
        }
    }

    public Double getBestTimeForTrack(String trackName) {
        return bestLapTimes.get(trackName);
    }


    public Map<String, Double> getAllBestTimes() {
        return bestLapTimes;
    }

    // Uloží štatistiky do súboru
    private void saveStatistics() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(SAVE_FILE))) {
            for (Map.Entry<String, Double> entry : bestLapTimes.entrySet()) {
                writer.println(entry.getKey() + ";" + entry.getValue());
            }
        } catch (IOException e) {
            System.err.println("Error saving statistics: " + e.getMessage());
        }
    }

    // Načíta štatistiky zo súboru
    private void loadStatistics() {
        File file = new File(SAVE_FILE);
        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split(";");
                    if (parts.length == 2) {
                        bestLapTimes.put(parts[0], Double.parseDouble(parts[1]));
                    }
                }
            } catch (IOException e) {
                System.err.println("Error loading statistics: " + e.getMessage());
            }
        }
    }
}
