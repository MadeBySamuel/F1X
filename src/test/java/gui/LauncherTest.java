package gui;

import org.junit.jupiter.api.Test;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;

import static org.junit.jupiter.api.Assertions.*;

/**
 * GUI test pre {@link Launcher} pomocou Robot API.
 */
class LauncherRobotTest {

    @Test
    void testLauncherEnterKeyClosesFrame() throws Exception {
        Launcher launcher = new Launcher();

        SwingUtilities.invokeLater(launcher::showIntro);

        Thread.sleep(1000);

        JFrame frame = launcher.getFrame();
        assertNotNull(frame, "Frame should not be null.");
        assertTrue(frame.isVisible(), "Frame should be visible after launching.");

        Robot robot = new Robot();
        robot.setAutoDelay(200);

        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);

        Thread.sleep(1000);

        assertFalse(frame.isDisplayable(), "Frame should be disposed after ENTER key.");
    }
}
