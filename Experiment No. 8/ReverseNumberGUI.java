/*
Write a GUI program to find the reverse of a given number using Swing (with IDE).
*/

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ReverseNumberGUI extends JFrame implements ActionListener {

    JLabel titleLabel, inputLabel, resultLabel;
    JTextField inputField, resultField;
    JButton reverseButton, clearButton;

    ReverseNumberGUI() {
        // Frame settings
        setTitle("Reverse Number - Swing GUI");
        setSize(420, 280);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(new Color(236, 240, 241));

        // Title Label
        titleLabel = new JLabel("Reverse of a Number");
        titleLabel.setBounds(110, 20, 220, 35);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(new Color(44, 62, 80));
        add(titleLabel);

        // Input Label
        inputLabel = new JLabel("Enter Number:");
        inputLabel.setBounds(40, 80, 120, 25);
        inputLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        add(inputLabel);

        // Input Field
        inputField = new JTextField();
        inputField.setBounds(170, 80, 180, 28);
        inputField.setFont(new Font("Arial", Font.PLAIN, 14));
        add(inputField);

        // Result Label
        resultLabel = new JLabel("Reversed Number:");
        resultLabel.setBounds(40, 130, 140, 25);
        resultLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        add(resultLabel);

        // Result Field (read-only)
        resultField = new JTextField();
        resultField.setBounds(170, 130, 180, 28);
        resultField.setFont(new Font("Arial", Font.BOLD, 14));
        resultField.setEditable(false);
        resultField.setBackground(new Color(220, 230, 220));
        add(resultField);

        // Reverse Button
        reverseButton = new JButton("Reverse");
        reverseButton.setBounds(80, 190, 110, 35);
        reverseButton.setFont(new Font("Arial", Font.BOLD, 13));
        reverseButton.setBackground(new Color(52, 152, 219));
        reverseButton.setForeground(Color.WHITE);
        reverseButton.setFocusPainted(false);
        reverseButton.addActionListener(this);
        add(reverseButton);

        // Clear Button
        clearButton = new JButton("Clear");
        clearButton.setBounds(220, 190, 110, 35);
        clearButton.setFont(new Font("Arial", Font.BOLD, 13));
        clearButton.setBackground(new Color(231, 76, 60));
        clearButton.setForeground(Color.WHITE);
        clearButton.setFocusPainted(false);
        clearButton.addActionListener(this);
        add(clearButton);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == reverseButton) {
            String input = inputField.getText().trim();
            if (input.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a number!", "Input Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                long number = Long.parseLong(input);
                long reversed = reverseNumber(number);
                resultField.setText(String.valueOf(reversed));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid input! Enter digits only.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (e.getSource() == clearButton) {
            inputField.setText("");
            resultField.setText("");
            inputField.requestFocus();
        }
    }

    // Logic to reverse a number
    long reverseNumber(long num) {
        long reversed = 0;
        boolean isNegative = num < 0;
        num = Math.abs(num);
        while (num != 0) {
            long digit = num % 10;
            reversed = reversed * 10 + digit;
            num /= 10;
        }
        return isNegative ? -reversed : reversed;
    }

    public static void main(String[] args) {
        new ReverseNumberGUI();
    }
}
