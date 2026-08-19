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
		String name = "Ross";
//		System.out.println(name.charAt(2));
//		System.out.println(name.toUpperCase());
//		System.out.println(name.toLowerCase());
//		for (char letter : name.toCharArray()) {
//			System.out.println(letter);
//		}
//		System.out.println();
//		System.out.println(name.startsWith("R"));
//		System.out.println(name.endsWith("s"));
//		System.out.println();
//
//		System.out.println(name.indexOf("o"));
//		System.out.println(name.indexOf("B"));
//
//		String fullName  = (name + " Swindle");
//		System.out.println(fullName);

//		StringBuilder sb = new StringBuilder("Bruce Springsteen ");
//		sb.append("is the artist ever");
//		sb.insert(24, " greatest");
//		sb.replace(34, 40, "rock singer");
//		System.out.println(sb.toString());
	}

	ArrayList<Shape> shapes = new ArrayList<>();

	Game() {

		shapes.add(new Shape(50, 50, 50, 50));
		shapes.add(new Shape(150, 100, 50, 50, 10, 10, Color.YELLOW, ShapeType.Rectangle));

		JFrame frame = new JFrame();
		this.setSize(1000, 800);
		frame.add(this);
		frame.pack();
		frame.setVisible(true);

		this.createBufferStrategy(2);

		Shape.setWorld(1000, 800);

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
		ArrayList<Shape> newShapes = new ArrayList<>();
		for (Shape shape : shapes) {
			boolean hitWall = shape.move();
			if (hitWall && shape.cansplit()) {
				int newDirX = shape.getDirX();
				int newDirY = shape.getDirY();
				int newX = shape.x;
				int newY = shape.y;
				boolean hitVerticalWall = shape.x == 0 || shape.x + shape.w == Shape.worldW;
				boolean hitHorizontalWall = shape.y == 0 || shape.y + shape.h == Shape.worldH;
				if (hitVerticalWall && hitHorizontalWall) {
					newDirX = shape.getDirX() > 0 ? 5 : -5;
					newX += newDirX;
					newY += newDirY;
				} else if (hitVerticalWall) {
					newDirY = -shape.getDirY();
				} else if (hitHorizontalWall) {
					newDirX = -shape.getDirX();
				}
				Color newColor = Color.RED;
				ShapeType newShapeType = ShapeType.Oval;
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

				int randomShape = (int) (Math.random() * 5);
				if (randomShape == 0) {
					newShapeType = ShapeType.Oval;
				} else if (randomShape == 1) {
					newShapeType = ShapeType.Rectangle;
				} else if (randomShape == 2) {
					newShapeType = ShapeType.ThreeDRectangle;
				} else if (randomShape == 3) {
					newShapeType = ShapeType.RoundRectangle;
				} else if (randomShape == 4) {
					newShapeType = ShapeType.Arc;
				}

				Shape newShape = new Shape(newX, newY, shape.w, shape.h, newDirX, newDirY, newColor, newShapeType);

				newShape.startsplitcooldown();

				newShapes.add(newShape);

				shape.startsplitcooldown();

			}
		}

		shapes.addAll(newShapes);

		BufferStrategy bs = this.getBufferStrategy();
		Graphics g = bs.getDrawGraphics();

		paint(g);
		g.dispose();

		bs.show();
	}

	public void paint(Graphics g) {

		g.clearRect(0, 0, getWidth(), getHeight());

		g.drawRect(0, 0, Shape.worldW, Shape.worldH);

		for (Shape shape : shapes) {
			g.setColor(shape.getColor());
			if (shape.getShapeType() == ShapeType.Oval) {
				g.fillOval(shape.x, shape.y, shape.w, shape.h);
			} else if (shape.getShapeType() == ShapeType.Rectangle) {
				g.fillRect(shape.x, shape.y, shape.w, shape.h);
			} else if (shape.getShapeType() == ShapeType.ThreeDRectangle) {
				g.fill3DRect(shape.x, shape.y, shape.w, shape.h, true);
			} else if (shape.getShapeType() == ShapeType.RoundRectangle) {
				g.fillRoundRect(shape.x, shape.y, shape.w, shape.h, 20, 20);
			} else if (shape.getShapeType() == ShapeType.Arc) {
				g.fillArc(shape.x, shape.y, shape.w, shape.h, 0, 100);
			}
		}
	}

	@Override
	public void update(Graphics g) {
		paint(g);
	}
}