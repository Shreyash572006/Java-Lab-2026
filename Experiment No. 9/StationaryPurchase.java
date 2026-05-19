/*
Implement the following problem statement using IntelliJ IDEA:
Stationary Purchase System - A GUI with checkboxes for Notebook @ 50, Pen @ 30, Pencil @ 10.
On clicking Order, ask quantity for each selected item, show total, and confirm order.
*/

import javax.swing.*;
import java.awt.*;

public class StationaryPurchase extends JFrame {

    JCheckBox notebook = new JCheckBox("Notebook @ 50");
    JCheckBox pen      = new JCheckBox("Pen @ 30");
    JCheckBox pencil   = new JCheckBox("Pencil @ 10");

    int[] prices = {50, 30, 10};
    JCheckBox[] items = {notebook, pen, pencil};

    public StationaryPurchase() {
        setTitle("Stationary Purchase System");
        setSize(320, 280);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 1, 10, 10));
        getContentPane().setBackground(Color.WHITE);

        JLabel title = new JLabel("Stationary Purchase System", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        add(title);
        add(notebook);
        add(pen);
        add(pencil);

        JButton order = new JButton("Order");
        order.addActionListener(e -> placeOrder());
        add(order);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    void placeOrder() {
        double total = 0;
        StringBuilder msg = new StringBuilder();

        for (int i = 0; i < items.length; i++) {
            if (items[i].isSelected()) {
                String name = items[i].getText().split(" ")[0];
                String input = JOptionPane.showInputDialog(this, "Enter Quantity for " + name);
                if (input == null) return;
                try {
                    int qty = Integer.parseInt(input.trim());
                    double itemTotal = qty * prices[i];
                    total += itemTotal;
                    msg.append(name).append(" Quantity: ").append(qty)
                       .append("  Total:").append(itemTotal).append("\n");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Invalid quantity for " + name, "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
        }

        if (msg.length() == 0) {
            JOptionPane.showMessageDialog(this, "Please select at least one item.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        msg.append("------------------\nTotal: ").append(total);
        JOptionPane.showMessageDialog(this, msg.toString(), "Message", JOptionPane.INFORMATION_MESSAGE);
        JOptionPane.showMessageDialog(this, "Successfully Ordered.", "Alert", JOptionPane.WARNING_MESSAGE);
    }

    public static void main(String[] args) {
        new StationaryPurchase();
    }
}
