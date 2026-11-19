package f1game.teamsFactory;

import f1game.game.F1Driver;
import f1game.game.FormulaTemplete;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WilliamsFactoryTest {

    @Test
    void testCreateTeam() {
        WilliamsFactory factory = new WilliamsFactory();
        FormulaTemplete team = factory.createTeam();

        assertNotNull(team, "Team should not be null.");
        assertEquals("Williams", team.getF1teamName(), "Team name should be Williams.");
        assertEquals(3, team.getAcceleration(), "Acceleration should be 3.");
        assertEquals(42, team.getMaxSpeed(), "Max speed should be 42.");

        F1Driver driver1 = team.getDriver1();
        F1Driver driver2 = team.getDriver2();

        assertNotNull(driver1, "Driver 1 should not be null.");
        assertNotNull(driver2, "Driver 2 should not be null.");

        assertEquals("Alex Albon", driver1.getName());
        assertEquals("ALB", driver1.getShortname());
        assertEquals("Great Britain", driver1.getNationality());

        assertEquals("Nicholas Latifi", driver2.getName());
        assertEquals("LAT", driver2.getShortname());
        assertEquals("Canada", driver2.getNationality());
    }

}