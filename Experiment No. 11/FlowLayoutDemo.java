/*
FlowLayout: Create a Java program using FlowLayout (aligned left, with horizontal gap
10px and vertical gap 20px) that adds three checkboxes labeled "Java", "Python", and
"C++" into the frame.
*/

import javax.swing.*;
import java.awt.*;

public class FlowLayoutDemo extends JFrame {

    public FlowLayoutDemo() {
        setTitle("FlowLayout Demo");
        setSize(350, 150);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout(FlowLayout.LEFT, 10, 20));

        add(new JCheckBox("Java"));
        add(new JCheckBox("Python"));
        add(new JCheckBox("C++"));

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) { new FlowLayoutDemo(); }
}
