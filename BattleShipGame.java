import java.awt.*;
import java.util.Random;
import javax.swing.*;

public class BattleShipGame {

    private static final int SIZE = 10;
    private static final int SHIP_LENGTH = 3;

    private JFrame frame;
    private JButton[][] playerButtons = new JButton[SIZE][SIZE];
    private JButton[][] enemyButtons = new JButton[SIZE][SIZE];

    private boolean[][] playerShips = new boolean[SIZE][SIZE];
    private boolean[][] enemyShips = new boolean[SIZE][SIZE];

    private int enemyShipHits = 0;
    private int playerShipHits = 0;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BattleShipGame().createUI());
    }

    private void createUI() {
        frame = new JFrame("Schiffe versenken – Grundversion");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(1, 2));

        JPanel playerPanel = new JPanel(new GridLayout(SIZE, SIZE));
        JPanel enemyPanel = new JPanel(new GridLayout(SIZE, SIZE));

        // Spielerfeld (nur Anzeige)
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                JButton b = new JButton();
                b.setEnabled(false);  // nicht anklickbar
                playerButtons[r][c] = b;
                playerPanel.add(b);
            }
        }

        // Gegnerfeld (anklickbar)
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                int row = r;
                int col = c;

                JButton b = new JButton();
                enemyButtons[r][c] = b;

                b.addActionListener(e -> handlePlayerShot(row, col));

                enemyPanel.add(b);
            }
        }

        // Schiffe zufällig platzieren
        placeShipRandom(playerShips);
        placeShipRandom(enemyShips);

        // Spieler-Schiffe zur Anzeige markieren
        showPlayerShips();

        frame.add(playerPanel);
        frame.add(enemyPanel);

        frame.setSize(800, 600);
        frame.setVisible(true);
        
    }

    /** Zufälliges Schiff (3 Felder) platzieren */
    private void placeShipRandom(boolean[][] grid) {
        Random rnd = new Random();
        boolean placed = false;

        while (!placed) {
            int r = rnd.nextInt(SIZE);
            int c = rnd.nextInt(SIZE);
            boolean horizontal = rnd.nextBoolean();

            if (horizontal && c + SHIP_LENGTH <= SIZE) {
                for (int i = 0; i < SHIP_LENGTH; i++)
                    grid[r][c + i] = true;
                placed = true;
            } else if (!horizontal && r + SHIP_LENGTH <= SIZE) {
                for (int i = 0; i < SHIP_LENGTH; i++)
                    grid[r + i][c] = true;
                placed = true;
            }
        }
    }

    /** Spielerfeld grafisch markieren */
    private void showPlayerShips() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (playerShips[r][c]) {
                    playerButtons[r][c].setBackground(Color.LIGHT_GRAY);
                }
            }
        }
    }

    /** Spieler greift das gegnerische Feld an */
    private void handlePlayerShot(int r, int c) {
        JButton b = enemyButtons[r][c];

        if (!b.isEnabled()) return; // schon geschossen

        b.setEnabled(false);

        if (enemyShips[r][c]) {
            b.setBackground(Color.RED);
            enemyShipHits++;

            if (enemyShipHits == SHIP_LENGTH) {
                JOptionPane.showMessageDialog(frame, "Du hast gewonnen!");
                disableAllButtons();
            }

        } else {
            b.setBackground(Color.BLUE);
            enemyTurn();
        }
    }

    /** Gegner schießt zufällig auf das Spielerfeld */
    private void enemyTurn() {
        Random rnd = new Random();
        int r, c;
        r = rnd.nextInt(SIZE);
        c = rnd.nextInt(SIZE);
        JButton b = playerButtons[r][c];
        b.setEnabled(false);

        if (playerShips[r][c]) {
            b.setBackground(Color.RED);
            playerShipHits++;

            if (playerShipHits == SHIP_LENGTH) {
                JOptionPane.showMessageDialog(frame, "Der Computer hat gewonnen!");
                disableAllButtons();
            }

        } else {
            b.setBackground(Color.BLUE);
        }
    }

    /** Alle Buttons deaktivieren (Spiel vorbei) */
    private void disableAllButtons() {
        for (JButton[] row : enemyButtons) {
            for (JButton b : row) b.setEnabled(false);
        }
        for (JButton[] row : playerButtons) {
            for (JButton b : row) b.setEnabled(false);
        }
    }
}
