package f1game.teamsFactory;

import f1game.game.F1Driver;
import f1game.game.FormulaTemplete;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MercedesFactoryTest {

    @Test
    void testCreateTeam() {
        MercedesFactory factory = new MercedesFactory();
        FormulaTemplete team = factory.createTeam();

        assertNotNull(team, "Team should not be null.");
        assertEquals("Mercedes", team.getF1teamName(), "Team name should be Mercedes.");
        assertEquals(5, team.getAcceleration(), "Acceleration should be 5.");
        assertEquals(58, team.getMaxSpeed(), "Max speed should be 58.");

        F1Driver driver1 = team.getDriver1();
        F1Driver driver2 = team.getDriver2();

        assertNotNull(driver1, "Driver 1 should not be null.");
        assertNotNull(driver2, "Driver 2 should not be null.");

        assertEquals("Lewis Hamilton", driver1.getName());
        assertEquals("HAM", driver1.getShortname());
        assertEquals("Great Britain", driver1.getNationality());

        assertEquals("George Russell", driver2.getName());
        assertEquals("RUS", driver2.getShortname());
        assertEquals("Great Britain", driver2.getNationality());
    }

}