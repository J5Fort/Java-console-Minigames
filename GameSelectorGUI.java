import java.awt.*;
import java.awt.event.ActionEvent;
import javax.swing.*;

public class GameSelectorGUI {
    

    public static void main(String[] args) {
        SwingUtilities.invokeLater(GameSelectorGUI::createAndShowGUI);
    }

    private static void createAndShowGUI() {
        JFrame frame = new JFrame("Videospiel-Auswahl");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);
        frame.setLocationRelativeTo(null);

        // Panel für die Auswahl
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 1, 10, 10));

        JLabel label = new JLabel("Wähle ein Videospiel aus:", SwingConstants.CENTER);

        String[] games = {
                "Vier gewinnt",
                "Schiffe versenken",
                "YOU HAVE FUCKING UNO"
        };

        JComboBox<String> gameBox = new JComboBox<>(games);

        JButton startButton = new JButton("Starten");
        JLabel resultLabel = new JLabel("", SwingConstants.CENTER);

        startButton.addActionListener((ActionEvent e) -> {
            String selectedGame = (String) gameBox.getSelectedItem();
            resultLabel.setText("Du hast gewählt: " + selectedGame);
            switch(selectedGame)
            {
            case "Schiffe versenken" : 
                {
                    BattleShipGame sv = new BattleShipGame();
                    sv.main(games);
                }
            
            case "Vier gewinnt" :
                {
                    ConnectFour cf = new ConnectFour();
                    cf.main(games);
                }
            }
        });    

        // Komponenten hinzufügen
        panel.add(label);
        panel.add(gameBox);
        panel.add(startButton);

        frame.setLayout(new BorderLayout());
        frame.add(panel, BorderLayout.CENTER);
        frame.add(resultLabel, BorderLayout.SOUTH);

        frame.setVisible(true);
    }
}
