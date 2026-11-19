package gui;

import f1game.game.FormulaTemplete;
import f1game.game.F1Driver;
import f1game.gamemodes.Statistics;

import javax.swing.*;
import java.awt.*;
import java.util.Objects;

/**
 * TimeTrialDriverChooseingGUI umožňuje hráčovi vybrať si jedného z dvoch jazdcov tímu.
 * Po výbere jazdca sa hráč presunie na výber trate.
 * Trieda tiež uchováva vybraného jazdca v statickej premennej.
 */

public class TimeTrialDriverChooseingGUI {

    private final Statistics statistics;
    private final FormulaTemplete selectedTeam;
    private static F1Driver selectedDriver;


    public TimeTrialDriverChooseingGUI(Statistics statistics, FormulaTemplete selectedTeam) {
        this.statistics = statistics;
        this.selectedTeam = selectedTeam;
    }

    public void showDriverChoiceWindow() {
        JFrame frame = new JFrame("Choose Your Driver:");
        frame.setSize(1920, 1080);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setLocationRelativeTo(null);
        frame.setUndecorated(true);

        JPanel panel = new JPanel(new GridLayout(1, 2, 40, 0));
        panel.setBorder(BorderFactory.createEmptyBorder(60, 60, 60, 60));
        panel.setOpaque(false);

        JLabel titleLabel = new JLabel("Choose your driver for racing");
        titleLabel.setFont(new Font("Unispace", Font.BOLD, 30));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(30, 0, 30, 0));

        JPanel container = new JPanel(new BorderLayout());
        container.setOpaque(false);
        container.add(titleLabel, BorderLayout.NORTH);
        container.add(panel, BorderLayout.CENTER);

        F1Driver driver1 = selectedTeam.getDriver1();
        F1Driver driver2 = selectedTeam.getDriver2();

        JButton driver1Button = createDriverButton(driver1);
        JButton driver2Button = createDriverButton(driver2);

        driver1Button.addActionListener(e -> {
            selectedDriver = driver1;
            frame.dispose();
            new TrackSelectorGUI(statistics).launchTrackSelectorGUI(); // ✅ odovzdávame statistics
        });

        driver2Button.addActionListener(e -> {
            selectedDriver = driver2;
            frame.dispose();
            new TrackSelectorGUI(statistics).launchTrackSelectorGUI(); // ✅ odovzdávame statistics
        });

        panel.add(driver1Button);
        panel.add(driver2Button);

        JPanel backgroundPanel = new JPanel(new BorderLayout()) {
            Image bg = new ImageIcon(Objects.requireNonNull(
                    getClass().getResource("/BackgroundPhotos/DriverChoosingBackground.png")))
                    .getImage()
                    .getScaledInstance(1920, 1080, Image.SCALE_SMOOTH);

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
            }
        };

        backgroundPanel.add(container, BorderLayout.CENTER);
        frame.setContentPane(backgroundPanel);
        frame.setVisible(true);
    }

    private JButton createDriverButton(F1Driver driver) {
        String text = String.format(
                "<html><center><b>%s</b><br/>%s<br/>(%s)</center></html>",
                driver.getName(), driver.getShortname(), driver.getNationality()
        );

        ImageIcon icon = driver.getDriverPicture();
        Image scaledIcon = icon.getImage().getScaledInstance(500, 500, Image.SCALE_SMOOTH);
        ImageIcon scaledIconIcon = new ImageIcon(scaledIcon);

        JButton button = new JButton(text, scaledIconIcon);
        button.setFont(new Font("Unispace", Font.PLAIN, 25));
        button.setFocusPainted(false);
        button.setHorizontalTextPosition(SwingConstants.CENTER);
        button.setVerticalTextPosition(SwingConstants.TOP);
        return button;
    }

    public static F1Driver getSelectedDriver() {
        return selectedDriver;
    }

    public static void setSelectedDriver(F1Driver driver) {
        selectedDriver = driver;
    }
}
