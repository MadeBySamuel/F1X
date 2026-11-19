package f1game.gamemodes;

import f1game.game.FormulaTemplete;
import f1game.game.RaceTrack;
import f1game.game.UserInput;
import f1game.teamsFactory.RedBullFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.swing.*;

import static org.junit.jupiter.api.Assertions.*;

class TimeTrialTest {

    private TimeTrial timeTrial;
    private UserInput userInput;

    @BeforeEach
    void setUp() {
        RaceTrack track = new RaceTrack("AustinGP", "USA", 3, 500, "/GrandPrixTrackModels/AustinGP.png", 0,500, 500);
        Statistics statistics = new Statistics();
        timeTrial = new TimeTrial(track, statistics);

        FormulaTemplete car = new RedBullFactory().createTeam();
        userInput = new UserInput(new JPanel(), car, car.getCarModel(), 500, 500);
        userInput.setPosition(500, 500);
    }

    @Test
    void testInitialState() {
        assertEquals(0, timeTrial.getElapsedTime(), 0.001);
        assertEquals(0, timeTrial.getLaps());
        assertEquals(500, timeTrial.getMaxLaps());
        assertTrue(timeTrial.getLapTimes().isEmpty());
        assertTrue(timeTrial.getRaceTimes().isEmpty());
    }

    @Test
    void testLapCompletion() {
        timeTrial.update(userInput, 1.0);
        userInput.setPosition(505, 505);
        timeTrial.update(userInput, 1.0);

        assertEquals(1, timeTrial.getLaps());
        assertEquals(1, timeTrial.getLapTimes().size());
    }

    @Test
    void testRaceCompletion() {
        for (int i = 0; i < 4; i++) {
            userInput.setPosition(505, 505);
            timeTrial.update(userInput, 1.0);
            userInput.setPosition(600, 600);
            timeTrial.update(userInput, 0.5);
        }

        assertEquals(4, timeTrial.getLaps());
        assertEquals(0, timeTrial.getRaceTimes().size());
    }
}
