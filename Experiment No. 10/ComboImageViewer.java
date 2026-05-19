/*
Create a GUI with a JComboBox containing image names. On selection, display the
corresponding image using a JLabel and ItemListener.
*/

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class ComboImageViewer extends JFrame {

    String[] names  = {"Sunset", "Ocean", "Forest", "Mountain"};
    Color[]  colors = {new Color(255, 140, 0), new Color(30, 144, 255),
                       new Color(34, 139, 34),  new Color(105, 105, 105)};

    JLabel imageLabel = new JLabel("", JLabel.CENTER);
    JLabel textLabel  = new JLabel("Select an image", JLabel.CENTER);

    public ComboImageViewer() {
        setTitle("JComboBox Image Viewer");
        setSize(400, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JComboBox<String> combo = new JComboBox<>(names);
        combo.setFont(new Font("Arial", Font.PLAIN, 16));

        combo.addItemListener(e -> {
            int idx = combo.getSelectedIndex();
            imageLabel.setIcon(new ImageIcon(makeImage(colors[idx], names[idx])));
            textLabel.setText("Showing: " + names[idx]);
        });

        // Show first image on load
        imageLabel.setIcon(new ImageIcon(makeImage(colors[0], names[0])));
        textLabel.setText("Showing: " + names[0]);

        JPanel top = new JPanel();
        top.add(new JLabel("Select Image: "));
        top.add(combo);

        add(top, BorderLayout.NORTH);
        add(imageLabel, BorderLayout.CENTER);
        add(textLabel, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    BufferedImage makeImage(Color color, String label) {
        BufferedImage img = new BufferedImage(300, 200, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = img.createGraphics();
        g.setColor(color);
        g.fillRect(0, 0, 300, 200);
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 28));
        FontMetrics fm = g.getFontMetrics();
        g.drawString(label, (300 - fm.stringWidth(label)) / 2, 110);
        g.dispose();
        return img;
    }

    public static void main(String[] args) { new ComboImageViewer(); }
}
