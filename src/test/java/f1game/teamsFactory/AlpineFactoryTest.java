package f1game.teamsFactory;

import f1game.game.F1Driver;
import f1game.game.FormulaTemplete;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Jednoduchý unit test pre {@link AlpineFactory}.
 */
class AlpineFactoryTest {

    @Test
    void testCreateTeam() {
        AlpineFactory factory = new AlpineFactory();
        FormulaTemplete team = factory.createTeam();

        assertNotNull(team, "Team should not be null.");
        assertEquals("Alpine", team.getF1teamName(), "Team name should be Alpine.");
        assertEquals(4, team.getAcceleration(), "Acceleration should be 4.");
        assertEquals(52, team.getMaxSpeed(), "Max speed should be 52.");

        F1Driver driver1 = team.getDriver1();
        F1Driver driver2 = team.getDriver2();

        assertNotNull(driver1, "Driver 1 should not be null.");
        assertNotNull(driver2, "Driver 2 should not be null.");

        assertEquals("Esteban Ocon", driver1.getName());
        assertEquals("OCO", driver1.getShortname());
        assertEquals("France", driver1.getNationality());

        assertEquals("Fernando Alonso", driver2.getName());
        assertEquals("ALO", driver2.getShortname());
        assertEquals("Spain", driver2.getNationality());
    }
}
