/*
Aim: Implementing multithreading in Java.
Write a program that bounces a blue ball inside a JPanel. The ball should begin moving
with a mousePressed event. When the ball hits the edge of the JPanel, it should bounce off
the edge and continue in the opposite direction. The ball should be updated using a Runnable.
*/

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BouncingBall extends JPanel implements Runnable {

    int x = 100, y = 100, dx = 4, dy = 4, r = 20;
    Thread thread;

    public BouncingBall() {
        setBackground(Color.BLACK);
        addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                if (thread == null || !thread.isAlive()) {
                    thread = new Thread(BouncingBall.this);
                    thread.start();
                }
            }
        });
    }

    public void run() {
        while (true) {
            x += dx; y += dy;
            if (x <= r || x >= getWidth()  - r) dx = -dx;
            if (y <= r || y >= getHeight() - r) dy = -dy;
            repaint();
            try { Thread.sleep(15); } catch (InterruptedException e) { break; }
        }
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.BLUE);
        g.fillOval(x - r, y - r, r * 2, r * 2);
    }

    public static void main(String[] args) {
        JFrame f = new JFrame("Bouncing Ball");
        f.setSize(500, 400);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.add(new BouncingBall());
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
