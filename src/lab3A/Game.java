package lab3A;

import java.awt.*;
import java.awt.image.BufferStrategy;
import java.awt.event.*;
import java.util.*;
import java.util.Timer;
import javax.swing.*;

public class Game extends Canvas {
	public static void main(String[] args) {
		new Game();
	}

	// create an array of 3 balls
	ArrayList<Ball> balls = new ArrayList<>();

	// call this array balls

	Game() {

		balls.add(new Ball(50, 50, 50, 50));

		JFrame frame = new JFrame();
		this.setSize(1920, 1000);
		frame.add(this);
		frame.pack();
		frame.setVisible(true);

		this.createBufferStrategy(2);

		Ball.setWorld(1920, 1000);

		Timer t = new Timer();
		TimerTask tt = new TimerTask() {
			@Override
			public void run() {
				draw();
			}
		};

		t.schedule(tt, 0, 16);

		frame.addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				t.cancel();
				tt.cancel();
			}
		});
	}

	public void draw() {
		ArrayList<Ball> newBalls = new ArrayList<>();
		for (Ball ball : balls) {
			boolean hitWall = ball.move();
			if (hitWall && ball.cansplit()) {
				int newDirX = ball.getDirX();
				int newDirY = ball.getDirY();
				int newX = ball.x;
				int newY = ball.y;
				boolean hitVerticalWall = ball.x == 0 || ball.x + ball.w == Ball.worldW;
				boolean hitHorizontalWall = ball.y == 0 || ball.y + ball.h == Ball.worldH;
				if (hitVerticalWall && hitHorizontalWall) {
					newDirX = ball.getDirX() > 0 ? 5 : -5;
					newX += newDirX;
					newY += newDirY;
				} else if (hitVerticalWall) {
					newDirY = -ball.getDirY();
				} else if (hitHorizontalWall) {
					newDirX = -ball.getDirX();
				}
				Color newColor = Color.RED;
				int randomColor = (int) (Math.random() * 5);
				if (randomColor == 0) {
					newColor = Color.RED;
				} else if (randomColor == 1) {
					newColor = Color.BLUE;
				} else if (randomColor == 2) {
					newColor = Color.GREEN;
				} else if (randomColor == 3) {
					newColor = Color.YELLOW;
				} else if (randomColor == 4) {
					newColor = Color.MAGENTA;
				}

				Ball newBall = new Ball(newX, newY, ball.w, ball.h, newDirX, newDirY, newColor);

				newBall.startsplitcooldown();

				newBalls.add(newBall);

			}
		}

		balls.addAll(newBalls);

		BufferStrategy bs = this.getBufferStrategy();
		Graphics g = bs.getDrawGraphics();

		paint(g);
		g.dispose();

		bs.show();
	}

	public void paint(Graphics g) {

		g.clearRect(0, 0, getWidth(), getHeight());

		g.drawRect(0, 0, Ball.worldW, Ball.worldH);

		g.setColor(Color.blue);

		for (Ball ball : balls) {
			g.setColor(ball.color);
			g.fillOval(ball.x, ball.y, ball.w, ball.h);
		}
	}

	@Override
	public void update(Graphics g) {
		paint(g);
	}
}