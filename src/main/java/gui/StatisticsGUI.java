package gui;

import f1game.gamemodes.Statistics;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

/**
 * StatisticsGUI zodpovedá za zobrazenie najlepších časov hráča na jednotlivých tratiach.
 * Umožňuje používateľovi prehliadať svoje rekordy a vrátiť sa späť do hlavného menu.
 */

public class StatisticsGUI {

    private final Statistics statistics;
    public StatisticsGUI(Statistics statistics) {
        this.statistics = statistics;
    }

    public void createAndShowStatisticsGUI() {
        JFrame frame = new JFrame("Race Statistics");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setUndecorated(true);
        frame.setLayout(new BorderLayout());

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(Color.BLACK);

        JLabel titleLabel = new JLabel("Best Lap Times");
        titleLabel.setFont(new Font("Unispace", Font.BOLD, 40));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 30)));
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 30)));

        Map<String, Double> bestTimes = statistics.getAllBestTimes();
        if (bestTimes.isEmpty()) {
            JLabel noDataLabel = new JLabel("No race data available.");
            noDataLabel.setFont(new Font("Unispace", Font.PLAIN, 25));
            noDataLabel.setForeground(Color.WHITE);
            noDataLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            mainPanel.add(noDataLabel);
        } else {
            for (Map.Entry<String, Double> entry : bestTimes.entrySet()) {
                JLabel trackLabel = new JLabel(entry.getKey() + ": " + String.format("%.2f s", entry.getValue()));
                trackLabel.setFont(new Font("Unispace", Font.PLAIN, 30));
                trackLabel.setForeground(Color.WHITE);
                trackLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
                mainPanel.add(trackLabel);
                mainPanel.add(Box.createRigidArea(new Dimension(0, 15)));
            }
        }

        JButton backButton = new JButton("Back to Main Menu");
        backButton.setFont(new Font("Unispace", Font.PLAIN, 25));
        backButton.setBackground(new Color(143, 25, 146));
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);
        backButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        backButton.addActionListener(e -> {
            frame.dispose();
            new MainMenuGUI(statistics).createAndShowGUI(); // <-- správne, posielame Statistics
        });

        mainPanel.add(Box.createRigidArea(new Dimension(0, 50)));
        mainPanel.add(backButton);

        frame.add(mainPanel, BorderLayout.CENTER);
        frame.setVisible(true);
    }
}
