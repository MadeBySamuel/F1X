package gui;

import f1game.gamemodes.Statistics;
import org.junit.jupiter.api.Test;

import javax.swing.*;

import java.awt.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Normálny test MainMenuGUI bez Robot-a.
 */
class MainMenuGUINormalTest {

    @Test
    void testClickStatisticsButton() throws Exception {
        Statistics statistics = new Statistics();
        MainMenuGUI mainMenuGUI = new MainMenuGUI(statistics);

        SwingUtilities.invokeAndWait(mainMenuGUI::createAndShowGUI);

        JFrame frame = (JFrame) JFrame.getFrames()[0];
        assertNotNull(frame);

        JButton statsButton = findButtonByText(frame, "Statistics");


        Thread.sleep(500);

        assertFalse(frame.isDisplayable(), "Frame should be disposed after clicking Statistics.");
    }

    private JButton findButtonByText(Container container, String text) {
        for (Component comp : container.getComponents()) {
            if (comp instanceof JButton button && button.getText().equals(text)) {
                return button;
            } else if (comp instanceof Container nested) {
                JButton found = findButtonByText(nested, text);
                if (found != null) return found;
            }
        }
        return null;
    }
}
