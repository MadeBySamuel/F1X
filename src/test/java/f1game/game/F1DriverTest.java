package f1game.game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.swing.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Jednoduchý unit test pre {@link F1Driver}.
 */
class F1DriverTest {

    private F1Driver driver;
    private FormulaTemplete mockTeam;
    private ImageIcon mockPicture;

    @BeforeEach
    void setUp() {
        mockPicture = new ImageIcon();
        mockTeam = new MockTeam();

        driver = new F1Driver("Lewis Hamilton", "HAM", "British", mockPicture, mockTeam);
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("Lewis Hamilton", driver.getName());
        assertEquals("HAM", driver.getShortname());
        assertEquals("British", driver.getNationality());
        assertEquals(mockPicture, driver.getDriverPicture());
        assertEquals(mockTeam, driver.getTeam());
    }

    @Test
    void testSetName() {
        driver.setName("Max Verstappen");
        assertEquals("Max Verstappen", driver.getName());
    }

    @Test
    void testSetShortname() {
        driver.setShortname("VER");
        assertEquals("VER", driver.getShortname());
    }

    @Test
    void testSetNationality() {
        driver.setNationality("Dutch");
        assertEquals("Dutch", driver.getNationality());
    }

    /**
     * Mock implementácia FormulaTemplete pre testovanie.
     */
    private static class MockTeam extends FormulaTemplete {
        public MockTeam() {
            super(
                    "MockTeam",     // f1TeamName
                    5.0,            // acceleration
                    300.0,          // maxSpeed
                    null,
                    null,
                    null,
                    null
            );
        }
    }
}
