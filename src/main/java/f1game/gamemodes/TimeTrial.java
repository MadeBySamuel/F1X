// === TimeTrial.java ===
package f1game.gamemodes;

import f1game.game.UserInput;
import f1game.game.RaceTrack;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/**
 * Trieda TimeTrial spracováva logiku časovky: meranie času, kolá a ukončenie pretekov.
 */
public class TimeTrial {

    private static final Logger logger = Logger.getLogger(TimeTrial.class.getName());


    private final RaceTrack track;
    private final Statistics statistics;

    private double elapsedTime = 0;
    private double lapElapsedTime = 0;
    private int laps = 0;
    private final int maxLaps;
    private final int startX;
    private final int startY;
    private final int lapDetectionRadius = 60;
    private boolean crossedStartLine = false;

    private final List<Double> raceTimes = new ArrayList<>();
    private final List<Double> lapTimes = new ArrayList<>();



    public TimeTrial(RaceTrack track, Statistics statistics) {
        this.track = track;
        this.statistics = statistics;
        this.maxLaps = track.getLaps();
        this.startX = track.getStartX();
        this.startY = track.getStartY();
    }

    public void update(UserInput userInput, double deltaTime) {
        elapsedTime += deltaTime;
        lapElapsedTime += deltaTime;
        checkLapCompletion(userInput);
    }

    private void checkLapCompletion(UserInput userInput) {
        double carX = userInput.getX();
        double carY = userInput.getY();
        double distance = Math.hypot(carX - startX, carY - startY);

        if (distance < lapDetectionRadius) {
            if (!crossedStartLine) {
                laps++;
                crossedStartLine = true;
                lapTimes.add(lapElapsedTime);
                lapElapsedTime = 0;
            }
        } else {
            crossedStartLine = false;
        }

        if (laps > maxLaps) {
            finishRace(userInput);
        }
    }

    private void finishRace(UserInput userInput) {
        raceTimes.add(elapsedTime);
        System.out.println("Race finished! Time: " + String.format("%.2f", elapsedTime) + " s");

        statistics.updateBestTime(track.getTrackName(), elapsedTime);

        elapsedTime = 0;
        laps = 0;
        lapTimes.clear();
        lapElapsedTime = 0;
        userInput.setPosition(startX, startY);
        logger.info("Times were resetted");

    }


    public double getElapsedTime() {
        return elapsedTime;
    }

    public int getLaps() {
        return laps;
    }

    public int getMaxLaps() {
        return maxLaps;
    }

    public List<Double> getLapTimes() {
        return lapTimes;
    }

    public List<Double> getRaceTimes() {
        return raceTimes;
    }
}
