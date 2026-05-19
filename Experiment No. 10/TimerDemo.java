/*
GUI Program to implement a simple Timer (using background events).
Include a Start and Stop button to control the timer.
*/

import javax.swing.*;
import java.awt.*;

public class TimerDemo extends JFrame {

    JLabel label = new JLabel("00:00:00", JLabel.CENTER);
    JButton start = new JButton("Start");
    JButton stop = new JButton("Stop");
    int seconds = 0;
    Timer timer;

    public TimerDemo() {
        setTitle("Simple Timer");
        setSize(320, 180);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        label.setFont(new Font("Arial", Font.BOLD, 48));
        add(label, BorderLayout.CENTER);

        timer = new Timer(1000, e -> {
            seconds++;
            label.setText(String.format("%02d:%02d:%02d",
                    seconds / 3600, (seconds % 3600) / 60, seconds % 60));
        });

        JPanel panel = new JPanel();
        start.setFont(new Font("Arial", Font.BOLD, 16));
        stop.setFont(new Font("Arial", Font.BOLD, 16));

        start.addActionListener(e -> timer.start());
        stop.addActionListener(e -> {
            timer.stop();
            seconds = 0;
            label.setText("00:00:00");
        });

        panel.add(start);
        panel.add(stop);
        add(panel, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new TimerDemo();
    }
}
