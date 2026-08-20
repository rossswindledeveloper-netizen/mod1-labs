package lab7;

import java.awt.Color;
import java.awt.Point;

public class Circle extends Shape {

	double radius;

	public Circle(Color colour, Point position, double radius) {
		super(colour, position);
		this.radius = radius;
	}

	double getRadius() {
		return radius;
	}

	void setRadius(double radius) {
		this.radius = radius;
	}

	double getArea() {
		return Math.PI * radius * radius;
	}

	double getCircumference() {
		return 2 * Math.PI * radius;
	}

	double getDiameter() {
		return 2 * radius;
	}

	void printCharacteristics() {
		System.out.println(getCharacteristics()
				+ "\nRadius: " + radius
				+ "\nArea: " + getArea()
				+ "\nCircumference: " + getCircumference()
				+ "\nDiameter: " +getDiameter());
	}
}
