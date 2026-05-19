/*
GUI Program to display the current mouse coordinates on the window.
*/

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MouseCoordinates extends JFrame {

    JLabel label = new JLabel("Move mouse over the window...", JLabel.CENTER);

    public MouseCoordinates() {
        setTitle("Mouse Coordinates");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        label.setFont(new Font("Arial", Font.BOLD, 18));
        add(label, BorderLayout.CENTER);

        addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseMoved(MouseEvent e) {
                label.setText("X: " + e.getX() + "  |  Y: " + e.getY());
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new MouseCoordinates();
    }
}
