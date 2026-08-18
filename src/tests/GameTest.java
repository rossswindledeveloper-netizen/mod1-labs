package tests;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.Timer;
import javax.swing.*;

public class GameTest extends Canvas {

    public static void main(String[] args) {
        new GameTest();
    }

    BallTest[] balls = new BallTest[3];

    GameTest() {

        balls[0] = new BallTest(20, 30, 50, 60);
        balls[1] = new BallTest(50, 35, 46, 30);
        balls[2] = new BallTest(10, 10, 10, 10);

        JFrame frame = new JFrame();

        this.setSize(400, 400);

        frame.add(this);
        frame.pack();
        frame.setVisible(true);

        BallTest.setWorld(300, 300);

        Timer t = new Timer();

        TimerTask tt = new TimerTask() {
            @Override
            public void run() {
                draw();
            }
        };

        t.schedule(tt, 0, 50);

        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                t.cancel();
                tt.cancel();
            }
        });
    }

    public void draw() {

        for (BallTest ball : balls) {
            ball.move();
        }

        this.repaint();
    }

    public void paint(Graphics g) {

        g.drawRect(0, 0, BallTest.worldW, BallTest.worldH);

        g.setColor(Color.BLUE);

        for (BallTest ball : balls) {
            g.fillOval(ball.x, ball.y, ball.w, ball.h);
        }
    }
}