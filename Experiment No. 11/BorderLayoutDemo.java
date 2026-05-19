/*
Border Layout: Implement following Example of Border Layout.
Enter a number and convert it to Binary, Octal, or Hex using BorderLayout.
*/

import javax.swing.*;
import java.awt.*;

public class BorderLayoutDemo extends JFrame {

    JTextField input  = new JTextField(10);
    JTextField result = new JTextField(15);

    public BorderLayoutDemo() {
        setTitle("Border Layout Demo");
        setSize(400, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));

        // NORTH - input
        JPanel north = new JPanel();
        north.add(new JLabel("Enter the number"));
        north.add(input);
        add(north, BorderLayout.NORTH);

        // CENTER - conversion buttons
        JPanel center = new JPanel(new GridLayout(1, 3));
        for (String[] btn : new String[][]{{"Binary","2"},{"Octal","8"},{"Hex","16"}}) {
            JButton b = new JButton(btn[0]);
            b.addActionListener(e -> {
                try {
                    int n = Integer.parseInt(input.getText().trim());
                    result.setText(
                        btn[1].equals("2")  ? Integer.toBinaryString(n) :
                        btn[1].equals("8")  ? Integer.toOctalString(n)  :
                                              Integer.toHexString(n).toUpperCase()
                    );
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Enter a valid integer!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });
            center.add(b);
        }
        add(center, BorderLayout.CENTER);

        // SOUTH - result
        JPanel south = new JPanel();
        result.setEditable(false);
        south.add(new JLabel("Result"));
        south.add(result);
        add(south, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) { new BorderLayoutDemo(); }
}
