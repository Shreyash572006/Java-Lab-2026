/*
GUI with a JTextArea and a label. As the user types, show the character count and word
count in real-time using a KeyListener.
*/

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CharWordCounter extends JFrame {

    JTextArea textArea = new JTextArea();
    JLabel countLabel  = new JLabel("Characters: 0  |  Words: 0", JLabel.CENTER);

    public CharWordCounter() {
        setTitle("Character & Word Counter");
        setSize(420, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));

        textArea.setFont(new Font("Arial", Font.PLAIN, 16));
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);

        textArea.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                String text = textArea.getText();
                int chars = text.length();
                int words = text.trim().isEmpty() ? 0 : text.trim().split("\\s+").length;
                countLabel.setText("Characters: " + chars + "  |  Words: " + words);
            }
        });

        countLabel.setFont(new Font("Arial", Font.BOLD, 15));
        countLabel.setBorder(BorderFactory.createEtchedBorder());

        add(new JLabel("  Type below:", JLabel.LEFT), BorderLayout.NORTH);
        add(new JScrollPane(textArea), BorderLayout.CENTER);
        add(countLabel, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) { new CharWordCounter(); }
}
