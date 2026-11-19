// === RaceGUI.java ===
package gui;

import f1game.effect.*;
import f1game.game.*;
import f1game.gamemodes.Statistics;
import f1game.gamemodes.TimeTrial;
import f1game.myexception.EffectApplicationException;
import f1game.myexception.InvalidRaceSetupException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.*;
import java.util.List;
import java.util.concurrent.*;

/**
 * RaceGUI je hlavná trieda, ktorá spravuje preteky.
 * Zodpovedá za spustenie hry, kreslenie prostredia, spracovanie efektov a hráčových vstupov.
 * Obsahuje vnútornú triedu RacePanel, ktorá spravuje vykresľovanie grafiky a aktualizáciu stavu hry.
 * V prípade stlačenia klávesy ESC sa preteky zastavia a používateľ je vrátený späť do hlavného menu.
 */
public class RaceGUI {

    private final Statistics statistics;
    private ScheduledExecutorService executor;

    public RaceGUI(Statistics statistics) {
        this.statistics = statistics;
    }

    /**
     * Spustí nové preteky na zadanom okruhu s vybraným tímom a jazdcom.
     *
     * @param team tím auta
     * @param driver jazdec vybraného tímu
     */
    public void startRace(RaceTrack track, FormulaTemplete team, F1Driver driver) {
            if (track == null || team == null || driver == null) {
                throw new InvalidRaceSetupException("Cannot start race: Track, Team, or Driver are missing.");
            }
        JFrame frame = new JFrame("Race: " + track.getTrackName());
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setUndecorated(true);
        frame.setLocationRelativeTo(null);

        frame.getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke("ESCAPE"), "RETURN_TO_MENU");

        frame.getRootPane().getActionMap()
                .put("RETURN_TO_MENU", new AbstractAction() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        stopGame();
                        frame.dispose();
                        new MainMenuGUI(statistics).createAndShowGUI();
                    }
                });

        RacePanel racePanel = new RacePanel(track, team, statistics);
        frame.setContentPane(racePanel);
        frame.setVisible(true);

        executor = Executors.newSingleThreadScheduledExecutor();
        final long[] lastTime = {System.nanoTime()};

        executor.scheduleAtFixedRate(() -> {
            long now = System.nanoTime();
            double deltaTime = (now - lastTime[0]) / 1e9;
            lastTime[0] = now;

            racePanel.updateGame(deltaTime);
            racePanel.repaint();
        }, 0, 16, TimeUnit.MILLISECONDS);
    }

    public void stopGame() {
        if (executor != null && !executor.isShutdown()) {
            executor.shutdown();
        }
    }
    /**
     * RacePanel je vnútorná trieda, ktorá reprezentuje samotnu trať.
     * Kreslí pozadie, auto, efekty a zobrazované informácie o čase a kolách.
     * Zodpovedá za aktualizáciu pozície auta a kontrolu kolízií s efektmi.
     */

    private static class RacePanel extends JPanel {

        private final Image background;
        private final UserInput userInput;
        private final List<Effect> effects;
        private final TimeTrial timeTrial;

        public RacePanel(RaceTrack track, FormulaTemplete team, Statistics statistics) {
            this.setFocusable(true);
            this.setLayout(null);
            this.setDoubleBuffered(true);

            background = new ImageIcon(Objects.requireNonNull(getClass().getResource(track.getBackgroundImagePath())))
                    .getImage()
                    .getScaledInstance(1920, 1080, Image.SCALE_SMOOTH);

            userInput = new UserInput(this, team, team.getCarModel(), 300.0, 300.0);
            userInput.setPosition(track.getStartX(), track.getStartY());
            userInput.setAngle(track.getStartAngle());

            Random random = new Random();
            effects = Arrays.asList(
                    new AccelerationBoost(random.nextInt(1500), random.nextInt(1000)),
                    new AccelerationDebuff(random.nextInt(1500), random.nextInt(1000)),
                    new SpeedBoost(random.nextInt(1500), random.nextInt(1000)),
                    new SpeedDebuff(random.nextInt(1500), random.nextInt(1000))
            );

            timeTrial = new TimeTrial(track, statistics);

            SwingUtilities.invokeLater(this::requestFocusInWindow);
        }

        /**
         * Aktualizuje stav hry – pohyb auta, aplikáciu efektov a aktualizáciu časov.
         *
         * @param deltaTime časový rozdiel od poslednej aktualizácie v sekundách
         */

        public void updateGame(double deltaTime) {
            userInput.update(deltaTime);

            for (Effect effect : effects) {
                effect.update(deltaTime);

                if (effect.isEffectActive() && effect.checkIfCollisionHappened(userInput.getX(), userInput.getY())) {
                    boolean before = effect.isEffectActive();

                    effect.applyEffect(userInput);

                    if (before && effect.isEffectActive()) {
                        // Efekt mal byť deaktivovaný alebo mal niečo urobiť, ale nič sa nestalo
                        throw new EffectApplicationException("Effect collision detected but effect was not properly applied: " + effect.getClass().getSimpleName());
                    }
                }
            }


            timeTrial.update(userInput, deltaTime);
        }

        /**
         * Vykreslí grafiku celej scény vrátane pozadia, auta, efektov a HUD.
         *
         */

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(background, 0, 0, getWidth(), getHeight(), this);

            for (Effect effect : effects) {
                effect.drawEffect(g);
            }

            userInput.drawCar(g);
            drawHUD(g);
        }
        /**
         * Vykreslí informačný panel (HUD) obsahujúci čas, počet kôl a časy jednotlivých kôl.
         *
         * @param g grafický kontext
         */
        private void drawHUD(Graphics g) {
            g.setColor(new Color(0, 227, 255));
            g.setFont(new Font("Unispace", Font.BOLD, 20));

            g.drawString(String.format("Time: %.2f s", timeTrial.getElapsedTime()), 30, 30);
            g.drawString("Laps: " + Math.min(timeTrial.getLaps(), timeTrial.getMaxLaps()) + "/" + timeTrial.getMaxLaps(), 30, 70);

            int yOffset = 130;
            int index = 1;

            for (double time : timeTrial.getLapTimes()) {
                if (time == 0) continue;
                g.drawString("Lap " + index + ": " + String.format("%.2f s", time), 30, yOffset);
                yOffset += 30;
                index++;
            }

            if (!timeTrial.getRaceTimes().isEmpty()) {
                g.setFont(new Font("Unispace", Font.PLAIN, 16));
                g.drawString("Previous Times:", 30, 500);
                yOffset = 530;
                index = 1;
                for (double time : timeTrial.getRaceTimes()) {
                    g.drawString(index + ". " + String.format("%.2f s", time), 30, yOffset);
                    yOffset += 30;
                    index++;
                }
            }
        }
    }
}
