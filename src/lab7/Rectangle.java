package lab7;

import java.awt.Color;
import java.awt.Point;

public class Rectangle extends Shape {

	double sideA;
	double sideB;

	public Rectangle(Color colour, Point position, double sideA, double sideB) {
		super(colour, position);
		this.sideA = sideA;
		this.sideB = sideB;

	}

	double getArea() {
		return sideA * sideB;
	}

	double getCircumference() {
		return (sideA + sideB) * 2;
	}

	String getCharacteristics() {
		return super.getCharacteristics() + "Area: " + getArea() + "\nCircumference: " + getCircumference();
	}
}
