/*
Design a standard calculator using Swing components that supports basic operations
(Addition, Subtraction, Multiplication, and Division). Implement this with IntelliJ IDEA.
Use JTextField, JButton, JFrame, JPanel with event handling.
*/

import javax.swing.*;
import java.awt.*;

public class Calculator extends JFrame {

    JTextField display = new JTextField("0");
    double n1; String op = "";

    public Calculator() {
        setTitle("Calculator"); setSize(280, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(3, 3));

        display.setFont(new Font("Arial", Font.BOLD, 26));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        add(display, BorderLayout.NORTH);

        JPanel p = new JPanel(new GridLayout(5, 4, 3, 3));
        for (String s : new String[]{"C","√","%","/","7","8","9","*","4","5","6","-","1","2","3","+","0",".","x²","="}) {
            JButton b = new JButton(s);
            b.setFont(new Font("Arial", Font.BOLD, 16));
            b.addActionListener(e -> {
                String t = display.getText();
                switch (s) {
                    case "C"  -> { display.setText("0"); op = ""; }
                    case "="  -> { calc(Double.parseDouble(t)); op = ""; }
                    case "x²" -> display.setText(fmt(Math.pow(Double.parseDouble(t), 2)));
                    case "√"  -> display.setText(fmt(Math.sqrt(Double.parseDouble(t))));
                    case "+", "-", "*", "/", "%" -> { n1 = Double.parseDouble(t); op = s; display.setText(""); }
                    default   -> display.setText(t.equals("0") ? s : t + s);
                }
            });
            p.add(b);
        }
        add(p, BorderLayout.CENTER);
        setVisible(true);
    }

    void calc(double n2) {
        double r = op.equals("+") ? n1+n2 : op.equals("-") ? n1-n2 :
                   op.equals("*") ? n1*n2 : op.equals("/") ? n1/n2 : n1%n2;
        display.setText(fmt(r));
    }

    String fmt(double v) { return v == (long)v ? String.valueOf((long)v) : String.valueOf(v); }

    public static void main(String[] args) { new Calculator(); }
}
