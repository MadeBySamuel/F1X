package f1game.teamsFactory;

import f1game.game.F1Driver;
import f1game.game.FormulaTemplete;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Jednoduchý unit test pre {@link AlfaRomeoFactory}.
 */
class AlfaRomeoFactoryTest {

    @Test
    void testCreateTeam() {
        AlfaRomeoFactory factory = new AlfaRomeoFactory();
        FormulaTemplete team = factory.createTeam();

        assertNotNull(team, "Team should not be null.");
        assertEquals("AlfaRomeo", team.getF1teamName(), "Team name should be AlfaRomeo.");
        assertEquals(3, team.getAcceleration(), "Acceleration should be 3.");
        assertEquals(56, team.getMaxSpeed(), "Max speed should be 56.");

        F1Driver driver1 = team.getDriver1();
        F1Driver driver2 = team.getDriver2();

        assertNotNull(driver1, "Driver 1 should not be null.");
        assertNotNull(driver2, "Driver 2 should not be null.");

        assertEquals("Guanyu Zhou", driver1.getName());
        assertEquals("ZHO", driver1.getShortname());
        assertEquals("China", driver1.getNationality());

        assertEquals("Valtteri Bottas", driver2.getName());
        assertEquals("BOT", driver2.getShortname());
        assertEquals("Finland", driver2.getNationality());
    }
}
