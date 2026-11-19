package f1game.game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Jednoduchý unit test pre {@link RaceTrack}.
 */
class RaceTrackTest {

    private RaceTrack track;

    @BeforeEach
    void setUp() {
        track = new RaceTrack(
                "Monaco GP", "Monaco", 3337f, 78, "/images/monaco.png", 90.0f, 100, 200
        );
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("Monaco GP", track.getTrackName());
        assertEquals("Monaco", track.getCountry());
        assertEquals(3337f, track.getLength());
        assertEquals(78, track.getLaps());
        assertEquals("/images/monaco.png", track.getBackgroundImagePath());
        assertEquals(100, track.getStartX());
        assertEquals(200, track.getStartY());
        assertEquals(90.0f, track.getStartAngle());
    }

    @Test
    void testSetters() {
        track.setTrackName("Silverstone GP");
        assertEquals("Silverstone GP", track.getTrackName());

        track.setCountry("UK");
        assertEquals("UK", track.getCountry());

        track.setLength(5891f);
        assertEquals(5891f, track.getLength());

        track.setLaps(52);
        assertEquals(52, track.getLaps());

        track.setBackgroundImagePath("/images/silverstone.png");
        assertEquals("/images/silverstone.png", track.getBackgroundImagePath());
    }
}
