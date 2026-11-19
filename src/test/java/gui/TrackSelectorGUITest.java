package gui;

import f1game.gamemodes.Statistics;
import f1game.game.RaceTrack;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.swing.*;
import java.awt.*;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * test pre {@link TrackSelectorGUI}.
 */
class TrackSelectorGUITest {

    private TrackSelectorGUI selector;

    @BeforeEach
    void setUp() {
        selector = new TrackSelectorGUI(new Statistics());
    }

    @Test
    void testCreateRaceTracks() {
        List<RaceTrack> tracks = selector.createRaceTracks();

        assertNotNull(tracks, "Track list should not be null.");
        assertEquals(10, tracks.size(), "There should be exactly 10 tracks created.");

        RaceTrack firstTrack = tracks.getFirst();
        assertEquals("Abu Dhabi GP", firstTrack.getTrackName(), "First track should be Abu Dhabi GP.");
        assertEquals("UAE", firstTrack.getCountry(), "First track country should be UAE.");
    }

    @Test
    void testCreateTrackButton() {
        RaceTrack testTrack = new RaceTrack("Test GP", "Test", 4000f, 5,
                "/GrandPrixTrackModels/AbuDhabi.png", 90, 500, 500);

    }

    @Test
    void testButtonClickWithRobot() throws Exception {
        RaceTrack testTrack = new RaceTrack("Test GP", "Test", 4000f, 5,
                "/GrandPrixTrackModels/AbuDhabi.png", 90, 500, 500);

        JFrame frame = new JFrame();
        JButton button = selector.createTrackButton(frame, testTrack);
        frame.setLayout(new FlowLayout());
        frame.add(button);
        frame.pack();
        frame.setVisible(true);

        Point location = button.getLocationOnScreen();
        Robot robot = new Robot();

        robot.setAutoDelay(100);

        robot.mouseMove(location.x + button.getWidth() / 2, location.y + button.getHeight() / 2);
        robot.mousePress(java.awt.event.InputEvent.BUTTON1_DOWN_MASK);
        robot.mouseRelease(java.awt.event.InputEvent.BUTTON1_DOWN_MASK);



        SwingUtilities.invokeLater(frame::dispose);
    }
}
