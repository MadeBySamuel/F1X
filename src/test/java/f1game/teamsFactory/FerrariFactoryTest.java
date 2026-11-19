package f1game.teamsFactory;

import f1game.game.F1Driver;
import f1game.game.FormulaTemplete;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FerrariFactoryTest {

    @Test
    void testCreateTeam() {
        FerrariFactory factory = new FerrariFactory();
        FormulaTemplete team = factory.createTeam();

        assertNotNull(team, "Team should not be null.");
        assertEquals("Ferrari", team.getF1teamName(), "Team name should be Ferrari.");
        assertEquals(5, team.getAcceleration(), "Acceleration should be 5.");
        assertEquals(52, team.getMaxSpeed(), "Max speed should be 52.");

        F1Driver driver1 = team.getDriver1();
        F1Driver driver2 = team.getDriver2();

        assertNotNull(driver1, "Driver 1 should not be null.");
        assertNotNull(driver2, "Driver 2 should not be null.");

        assertEquals("Charles Leclerc", driver1.getName());
        assertEquals("LEC", driver1.getShortname());
        assertEquals("Monaco", driver1.getNationality());

        assertEquals("Carlos Sainz", driver2.getName());
        assertEquals("SAI", driver2.getShortname());
        assertEquals("Spain", driver2.getNationality());
    }


}