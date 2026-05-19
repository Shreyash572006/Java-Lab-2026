/*
Create an application of Stopwatch using the concept of Multithreading.
*/

import javax.swing.*;
import java.awt.*;

public class Stopwatch extends JFrame implements Runnable {

    JLabel display = new JLabel("00:00:00", JLabel.CENTER);
    JButton start  = new JButton("Start");
    JButton stop   = new JButton("Stop");
    JButton reset  = new JButton("Reset");

    int secs = 0;
    boolean running = false;
    Thread thread;

    public Stopwatch() {
        setTitle("Stopwatch - Multithreading");
        setSize(350, 180);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        display.setFont(new Font("Arial", Font.BOLD, 52));
        add(display, BorderLayout.CENTER);

        JPanel panel = new JPanel();
        for (JButton btn : new JButton[]{start, stop, reset}) {
            btn.setFont(new Font("Arial", Font.BOLD, 15));
            panel.add(btn);
        }
        add(panel, BorderLayout.SOUTH);

        start.addActionListener(e -> {
            if (!running) {
                running = true;
                thread = new Thread(this);
                thread.start();
            }
        });

        stop.addActionListener(e -> running = false);

        reset.addActionListener(e -> {
            running = false;
            secs = 0;
            display.setText("00:00:00");
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void run() {
        while (running) {
            try { Thread.sleep(1000); } catch (InterruptedException e) { break; }
            if (running) {
                secs++;
                display.setText(String.format("%02d:%02d:%02d",
                    secs / 3600, (secs % 3600) / 60, secs % 60));
            }
        }
    }

    public static void main(String[] args) { new Stopwatch(); }
}
