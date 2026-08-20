package lab7;

import java.awt.Color;
import java.awt.Point;
import java.util.ArrayList;

public class Program {

	public static void main(String[] args) {

		ArrayList<Shape> shapes = new ArrayList<>();

		shapes.add(new Rectangle(Color.RED, new Point(10, 50), 10, 10));
		shapes.add(new Circle(Color.BLUE, new Point(50, 50), 30));
		shapes.add(new Sphere(Color.GREEN, new Point(80, 80), 60));

		for (Shape shape : shapes) {
			System.out.println("Colour: " + shape.getColour() + "\nPosition: " + shape.getPosition());
		}
//		System.out.println(rectangle.getCharacteristics());
//		circle.printCharacteristics();
//		sphere.getCharacteristics();
	}

}
