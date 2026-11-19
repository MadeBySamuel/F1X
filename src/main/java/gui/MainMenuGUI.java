package gui;

import f1game.gamemodes.Statistics;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Objects;

public class MainMenuGUI {

    private final Statistics statistics;

    public MainMenuGUI(Statistics statistics) {
        this.statistics = statistics;
    }

    /**
     * Vytvorí a zobrazí grafické používateľské rozhranie hlavného menu.
     * Umožňuje výber medzi Time Trial režimom, prehliadaním štatistík a ukončením hry.
     */

    public void createAndShowGUI() {

        JFrame frame = new JFrame("Main Menu");
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);

        ImageIcon background = new ImageIcon(Objects.requireNonNull(getClass().getResource("/BackgroundPhotos/MainMenuBackground.png")));
        JLabel backgroundLabel = new JLabel(background);
        backgroundLabel.setLayout(new GridBagLayout());
        backgroundLabel.setOpaque(false);

        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice gd = ge.getDefaultScreenDevice();
        frame.setUndecorated(true);
        gd.setFullScreenWindow(frame);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);

        JButton timeTrialButton = new JButton("Time Trial");
        JButton statsButton = new JButton("Statistics");
        JButton quitButton = new JButton("Quit");

        JButton[] buttons = {timeTrialButton, statsButton, quitButton};

        Font buttonFont = new Font("Unispace", Font.PLAIN, 25);
        Dimension buttonSize = new Dimension(300, 200);

        for (JButton button : buttons) {
            button.setFont(buttonFont);
            button.setPreferredSize(buttonSize);
            button.setBackground(new Color(143, 25, 146));
            button.setForeground(Color.WHITE);
            button.setCursor(new Cursor(Cursor.HAND_CURSOR));
            button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
            button.setFocusPainted(false);
            button.setOpaque(true);
        }

        statsButton.addActionListener(e -> {
            frame.dispose();
            new StatisticsGUI(statistics).createAndShowStatisticsGUI();
        });

        quitButton.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                    frame,
                    "Naozaj chceš ukončiť hru?", "Potvrdenie ukončenia", JOptionPane.YES_NO_OPTION
            );
            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        timeTrialButton.addActionListener((ActionEvent e) -> {
            TimeTrialGUI game = new TimeTrialGUI(statistics);
            game.launchQuickGameMenu();
            frame.dispose();
        });

        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        buttonPanel.setOpaque(false);
        for (JButton button : buttons) {
            buttonPanel.add(button);
        }

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.NORTH;
        gbc.insets = new Insets(100, 100, 0, 100);
        backgroundLabel.add(buttonPanel, gbc);

        frame.setContentPane(backgroundLabel);
        frame.setVisible(true);
    }
}
