/*
Write a GUI program to demonstrate the use of radio buttons (e.g., gender selection).
*/

import java.awt.*;
import java.awt.event.*;

public class Example3 extends Frame implements ActionListener {
    private Frame frame;
    private Label label;
    private Button button;
    public int count = 0;

    public Example3() {
        frame = new Frame("Example 3 of AWT Label");
        label = new Label("Check if a Number is Even or Odd");
        button = new Button("Calculate");

        button.addActionListener(this);

        frame.add(label, BorderLayout.CENTER);
        frame.add(button, BorderLayout.SOUTH);

        frame.setSize(300, 300);
        frame.setVisible(true);

        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == button) {
            String str;
            if (count % 2 == 0)
                str = count + " is Even";
            else
                str = count + " is odd";

            label.setText(str);
            count++;
        }
    }

    public static void main(String[] args) {
        Example3 example = new Example3();
    }
}