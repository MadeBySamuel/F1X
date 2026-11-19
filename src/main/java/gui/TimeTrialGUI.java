package gui;

import f1game.game.FormulaTemplete;
import f1game.teamsFactory.*;

import f1game.gamemodes.Statistics;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Objects;

/**
 * TimeTrialGUI je trieda, ktorá vytvára obrazovku výberu tímu pre režim Time Trial.
 * Umožňuje hráčovi vybrať si Formulu 1 tím, s ktorým chce pretekať.
 * Po výbere tímu sa hráč presunie na obrazovku výberu jazdca.
 */

public class TimeTrialGUI {

    private final Statistics statistics;

    public TimeTrialGUI(Statistics statistics) {
        this.statistics = statistics;
    }

    public void launchQuickGameMenu() {
        JFrame frame = new JFrame("Quick Game Menu");
        frame.setSize(1920, 1080);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setUndecorated(true);

        ImageIcon backgroundImage = new ImageIcon(Objects.requireNonNull(getClass().getResource("/BackgroundPhotos/BackgroundQuickGame.png")));
        JLabel backgroundLabel = new JLabel(backgroundImage);
        backgroundLabel.setLayout(new BorderLayout());

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setOpaque(false);

        JLabel titleLabel = new JLabel("Choose your team for racing ");
        titleLabel.setFont(new Font("Unispace", Font.BOLD, 30));
        titleLabel.setBorder(BorderFactory.createLineBorder(new Color(255, 255, 255)));
        titleLabel.setOpaque(true);
        titleLabel.setBackground(new Color(255, 255, 255));
        titleLabel.setPreferredSize(new Dimension(100, 50));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(2, 5, 40, 40));
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        List<FormulaTemplete> allTeams = List.of(
                new AlfaRomeoFactory().createTeam(),
                new AlphaTauriFactory().createTeam(),
                new AlpineFactory().createTeam(),
                new AstonMartinFactory().createTeam(),
                new FerrariFactory().createTeam(),
                new HaasFactory().createTeam(),
                new McLarenFactory().createTeam(),
                new MercedesFactory().createTeam(),
                new RedBullFactory().createTeam(),
                new WilliamsFactory().createTeam()
        );

        for (FormulaTemplete team : allTeams) {
            String buttonText = team.getF1teamName();

            ImageIcon logoIcon = team.getTeamLogo();
            ImageIcon carIcon = team.getCarModel();

            Image scaledLogo = logoIcon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
            Image scaledCar = carIcon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);

            ImageIcon resizedLogo = new ImageIcon(scaledLogo);
            ImageIcon resizedCar = new ImageIcon(scaledCar);

            JPanel teamPanel = new JPanel(new BorderLayout());
            teamPanel.setOpaque(false);

            JButton button = new JButton();
            button.setFont(new Font("Unispace", Font.PLAIN, 25));

            JLabel logoLabel = new JLabel(resizedLogo, JLabel.CENTER);
            JLabel carLabel = new JLabel(resizedCar, JLabel.CENTER);
            JLabel nameLabel = new JLabel(buttonText, JLabel.CENTER);

            nameLabel.setFont(new Font("Unispace", Font.PLAIN, 25));

            teamPanel.add(logoLabel, BorderLayout.NORTH);
            teamPanel.add(carLabel, BorderLayout.CENTER);
            teamPanel.add(nameLabel, BorderLayout.SOUTH);

            button.setLayout(new BorderLayout());
            button.add(teamPanel, BorderLayout.CENTER);

            button.setVerticalTextPosition(SwingConstants.BOTTOM);
            button.setHorizontalTextPosition(SwingConstants.CENTER);
            button.setFocusPainted(false);
            button.setBackground(new Color(255, 255, 255));
            button.setBorder(BorderFactory.createLineBorder(new Color(255, 255, 255)));

            button.addActionListener(e -> {
                frame.dispose();
                TimeTrialDriverChooseingGUI driverChooser = new TimeTrialDriverChooseingGUI(statistics, team);
                driverChooser.showDriverChoiceWindow();
            });

            buttonPanel.add(button);
        }

        backgroundLabel.add(mainPanel, BorderLayout.NORTH);
        backgroundLabel.add(buttonPanel, BorderLayout.CENTER);

        frame.setContentPane(backgroundLabel);
        frame.setVisible(true);
    }
}
