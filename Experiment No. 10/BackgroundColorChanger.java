/*
Write Java GUI Program using Swing to change background on selecting color.
*/

import javax.swing.*;
import java.awt.*;

public class BackgroundColorChanger extends JFrame {

    JPanel canvas = new JPanel();
    JLabel label = new JLabel("Click a color button to change background", JLabel.CENTER);

    public BackgroundColorChanger() {
        setTitle("Background Color Changer");
        setSize(450, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));

        canvas.setBackground(Color.WHITE);
        canvas.setLayout(new BorderLayout());
        label.setFont(new Font("Arial", Font.BOLD, 14));
        canvas.add(label, BorderLayout.CENTER);

        JPanel btnPanel = new JPanel();
        String[][] colorData = {
                { "Red", "255,0,0" }, { "Green", "0,200,0" }, { "Blue", "0,100,255" },
                { "Yellow", "255,220,0" }, { "Pink", "255,105,180" }, { "Custom...", null }
        };

        for (String[] cd : colorData) {
            JButton btn = new JButton(cd[0]);
            btn.setFont(new Font("Arial", Font.BOLD, 13));
            btn.addActionListener(e -> {
                Color chosen;
                if (cd[1] == null) {
                    chosen = JColorChooser.showDialog(this, "Pick a Color", canvas.getBackground());
                } else {
                    String[] rgb = cd[1].split(",");
                    chosen = new Color(Integer.parseInt(rgb[0]), Integer.parseInt(rgb[1]), Integer.parseInt(rgb[2]));
                }
                if (chosen != null) {
                    canvas.setBackground(chosen);
                    label.setText("Background: RGB(" + chosen.getRed() + ", " + chosen.getGreen() + ", "
                            + chosen.getBlue() + ")");
                }
            });
            btnPanel.add(btn);
        }

        add(canvas, BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new BackgroundColorChanger();
    }
}
