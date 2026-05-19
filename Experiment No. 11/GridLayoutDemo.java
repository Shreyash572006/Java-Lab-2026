/*
GridLayout: Create a program that demonstrates the use of GridLayout.
Display a 2x3 grid with numbers 1-6 inside each box.
When the user clicks any box, the number swaps with the previously clicked box.
*/

import javax.swing.*;
import java.awt.*;

public class GridLayoutDemo extends JFrame {

    JButton[] btns = new JButton[6];
    JButton lastClicked = null;

    public GridLayoutDemo() {
        setTitle("GridLayout Demo");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(2, 3, 5, 5));

        for (int i = 0; i < 6; i++) {
            btns[i] = new JButton(String.valueOf(i + 1));
            btns[i].setFont(new Font("Arial", Font.BOLD, 22));
            btns[i].addActionListener(e -> {
                JButton clicked = (JButton) e.getSource();
                if (lastClicked == null) {
                    lastClicked = clicked;
                    clicked.setBackground(Color.YELLOW);
                } else {
                    // Swap text
                    String temp = lastClicked.getText();
                    lastClicked.setText(clicked.getText());
                    clicked.setText(temp);
                    lastClicked.setBackground(null);
                    lastClicked = null;
                }
            });
            add(btns[i]);
        }

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) { new GridLayoutDemo(); }
}
