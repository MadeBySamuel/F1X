package f1game.teamsFactory;

import f1game.game.F1Driver;
import f1game.game.FormulaTemplete;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HaasFactoryTest {



    @Test
    void testCreateTeam() {
        HaasFactory factory = new HaasFactory();
        FormulaTemplete team = factory.createTeam();

        assertNotNull(team, "Team should not be null.");
        assertEquals("Haas", team.getF1teamName(), "Team name should be Haas.");
        assertEquals(3, team.getAcceleration(), "Acceleration should be 3.");
        assertEquals(56, team.getMaxSpeed(), "Max speed should be 56.");

        F1Driver driver1 = team.getDriver1();
        F1Driver driver2 = team.getDriver2();

        assertNotNull(driver1, "Driver 1 should not be null.");
        assertNotNull(driver2, "Driver 2 should not be null.");

        assertEquals("Kevin Magnussen", driver1.getName());
        assertEquals("MAG", driver1.getShortname());
        assertEquals("Denmark", driver1.getNationality());

        assertEquals("Mick Schumacher", driver2.getName());
        assertEquals("MSC", driver2.getShortname());
        assertEquals("Germany", driver2.getNationality());
    }
}