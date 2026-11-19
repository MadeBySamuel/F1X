package gui;

import f1game.gamemodes.Statistics;
import f1game.myexception.MissingBackgroundException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Objects;

/**
 * Spustí úvodnú obrazovku s animovaným textom a pozadím.
 * Po stlačení klávesy ENTER sa otvorí hlavné menu.
 */

public class Launcher {


    private JFrame frame;
    public void showIntro() {
        frame = new JFrame("Intro");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setUndecorated(true);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);


        // Vlastný panel pre vykreslenie obrázka a textu
        JPanel panel = new JPanel() {
            final ImageIcon background;

            {
                try {
                    background = new ImageIcon(Objects.requireNonNull(
                            getClass().getResource("/BackgroundPhotos/F1IntroScreen.png")));
                } catch (NullPointerException e) {
                    throw new MissingBackgroundException("Background image 'F1IntroScreen.png' not found!", e);
                }
            }

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                long time = System.currentTimeMillis() / 200;
                g.setFont(new Font("Unispace", Font.PLAIN, 45));
                FontMetrics fm = g.getFontMetrics();
                g.drawImage(background.getImage(), 0, 0, null);

                String line1 = "Press ENTER to continue";
                String line2 = "Made by Samuel Vojtašák";

                int x1 = (getWidth() - fm.stringWidth(line1)) / 2;
                int x2 = (getWidth() - fm.stringWidth(line2)) / 2 + 170;

                if (time % 2 == 0) {
                    g.setColor(new Color(255, 0, 0));
                } else {
                    g.setColor(new Color(216, 3, 125));
                }

                g.drawString(line1, x1, getHeight() / 2 + 220);
                g.setFont(new Font("Unispace", Font.PLAIN, 22));
                g.drawString(line2, x2, getHeight() / 2 + 300);
            }
        };



        panel.setFocusable(true);
        panel.requestFocusInWindow();
        new Timer(100, e -> panel.repaint()).start();

        panel.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    frame.dispose();
                    Statistics statistics = new Statistics();
                    SwingUtilities.invokeLater(() -> new MainMenuGUI(statistics).createAndShowGUI());
                }
            }
        });

        frame.setContentPane(panel);
        frame.setVisible(true);
    }

    public JFrame getFrame() {
        return frame;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Launcher().showIntro());
    }
}
