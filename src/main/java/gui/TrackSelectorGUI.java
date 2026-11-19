package gui;

import f1game.game.F1Driver;
import f1game.game.FormulaTemplete;
import f1game.game.RaceTrack;
import f1game.gamemodes.Statistics;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Objects;

/**
 * TrackSelectorGUI umožňuje hráčovi vybrať si trať pre Time Trial mód.
 * Po výbere trate sa automaticky spustí RaceGUI.
 */
public class TrackSelectorGUI {

    private final Statistics statistics;

    public TrackSelectorGUI(Statistics statistics) {
        this.statistics = statistics;
    }

    public void launchTrackSelectorGUI() {
        JFrame frame = new JFrame("Track Selector");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1920, 1080);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setUndecorated(true);

        ImageIcon icon = new ImageIcon(Objects.requireNonNull(getClass().getResource("/BackgroundPhotos/TrackSelectorBackground.png")));
        JLabel label = new JLabel(icon);
        label.setLayout(new BorderLayout());
        JPanel gridPanel = new JPanel(new GridLayout(2, 5, 30, 30));
        gridPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        gridPanel.setOpaque(false);

        List<RaceTrack> tracks = createRaceTracks();

        for (RaceTrack track : tracks) {
            JButton trackButton = createTrackButton(frame, track);
            gridPanel.add(trackButton);
        }
        label.add(gridPanel, BorderLayout.CENTER);
        frame.setContentPane(label);
        frame.setVisible(true);
    }

    JButton createTrackButton(JFrame frame, RaceTrack track) {
        ImageIcon icon = new ImageIcon(Objects.requireNonNull(getClass().getResource(track.getBackgroundImagePath())));
        Image scaled = icon.getImage().getScaledInstance(300, 160, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaled);

        String text = String.format(
                "<html><center><b>%s</b><br/>%s<br/><html>",
                track.getTrackName(), track.getCountry()
        );
        JButton button = new JButton(text, scaledIcon);

        button.setVerticalTextPosition(SwingConstants.BOTTOM);
        button.setHorizontalTextPosition(SwingConstants.CENTER);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setFocusPainted(false);
        button.setBackground(Color.LIGHT_GRAY);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addActionListener(e -> {
            F1Driver driver = TimeTrialDriverChooseingGUI.getSelectedDriver();
            FormulaTemplete team = driver.getTeam();
            new RaceGUI(statistics).startRace(track, team, driver);
            frame.dispose(); // zatvoriť výber trate po kliknutí
        });

        return button;
    }

    List<RaceTrack> createRaceTracks() {
        return List.of(
                new RaceTrack("Abu Dhabi GP", "UAE", 5554f, 5, "/GrandPrixTrackModels/AbuDhabi.png", 90, 950, 600),
                new RaceTrack("Monaco GP", "Monaco", 3337f, 4, "/GrandPrixTrackModels/MonacoGP.png", -70, 450, 400),
                new RaceTrack("Silverstone", "UK", 5891f, 3, "/GrandPrixTrackModels/SilverstoneGP.png", -120, 1300, 900),
                new RaceTrack("Zandvoort", "Netherlands", 4259f, 5, "/GrandPrixTrackModels/NetherlandsGP.png", 500, 500, 500),
                new RaceTrack("Spa", "Belgium", 7004f, 3, "/GrandPrixTrackModels/BelgiumGP.png", 100, 500, 50),
                new RaceTrack("Imola", "Italy", 4909f, 4, "/GrandPrixTrackModels/ImolaGP.png", 100, 500, 50),
                new RaceTrack("Mexico City", "Mexico", 4304f, 5, "/GrandPrixTrackModels/MexicoGP.png", 100, 500, 50),
                new RaceTrack("Australia GP", "Australia", 5303f, 4, "/GrandPrixTrackModels/AustraliaGP.png", 100, 500, 50),
                new RaceTrack("Singapore GP", "Singapore", 5063f, 5, "/GrandPrixTrackModels/SingapurGP.png", 100, 500, 50),
                new RaceTrack("Austin GP", "USA", 5513f, 3, "/GrandPrixTrackModels/AustinGP.png", 100, 500, 50)
        );
    }
}
