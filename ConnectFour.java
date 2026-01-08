import java.awt.*;
import javax.swing.*;

public class ConnectFour extends JFrame {
    private final int ROWS = 8;
    private final int COLS = 9;
    private final JButton[] columnButtons = new JButton[COLS];
    private final JLabel[][] cells = new JLabel[ROWS][COLS];
    private int[][] board = new int[ROWS][COLS];   // 0 = leer, 1 = Rot, 2 = Gelb
    private int currentPlayer = 1;

    public ConnectFour() {
        setTitle("4 Gewinnt – Einfaches Swing Beispiel");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel top = new JPanel(new GridLayout(1, COLS));
        for (int c = 0; c < COLS; c++) {
            int col = c;
            columnButtons[c] = new JButton("↓");
            columnButtons[c].setFont(new Font("Arial", Font.BOLD, 24));
            columnButtons[c].addActionListener(e -> dropDisk(col));
            top.add(columnButtons[c]);
        }
        add(top, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(ROWS, COLS));
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                cells[r][c] = new JLabel();
                cells[r][c].setOpaque(true);
                cells[r][c].setBackground(Color.WHITE);
                cells[r][c].setBorder(BorderFactory.createLineBorder(Color.BLACK));
                grid.add(cells[r][c]);
            }
        }
        add(grid, BorderLayout.CENTER);

        setSize(600, 600);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void dropDisk(int col) {
        for (int row = ROWS - 1; row >= 0; row--) {
            if (board[row][col] == 0) {
                board[row][col] = currentPlayer;
                cells[row][col].setBackground(currentPlayer == 1 ? Color.RED : Color.YELLOW);

                if (checkWin(row, col)) {
                    JOptionPane.showMessageDialog(this,
                            "Spieler " + currentPlayer + " hat gewonnen!");
                    resetBoard();
                }

                currentPlayer = (currentPlayer == 1) ? 2 : 1;
                return;
            }
        }
        JOptionPane.showMessageDialog(this, "Spalte ist voll!");
    }

    private boolean checkWin(int row, int col) {
        return (count(row, col, 1, 0) + count(row, col, -1, 0) >= 3) ||  // horizontal
               (count(row, col, 0, 1) + count(row, col, 0, -1) >= 3) ||  // vertikal
               (count(row, col, 1, 1) + count(row, col, -1, -1) >= 3) || // Diagonal /
               (count(row, col, 1, -1) + count(row, col, -1, 1) >= 3);   // Diagonal \
    }

    private int count(int r, int c, int dr, int dc) {
        int cnt = 0;
        int player = board[r][c];
        for (int i = 1; i < 4; i++) {
            int rr = r + dr * i;
            int cc = c + dc * i;
            if (rr < 0 || rr >= ROWS || cc < 0 || cc >= COLS) break;
            if (board[rr][cc] == player) cnt++;
            else break;
        }
        return cnt;
    }

    private void resetBoard() {
        board = new int[ROWS][COLS];
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                cells[r][c].setBackground(Color.WHITE);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ConnectFour::new);
    }

}

