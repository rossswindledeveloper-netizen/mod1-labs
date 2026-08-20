package lab7;

import java.awt.Color;
import java.awt.Point;

public class Sphere extends Circle {

	public Sphere(Color colour, Point position, double radius) {
		super(colour, position, radius);
	}

	double getVolume() {
		return 4.0 / 3.0 * Math.PI * Math.pow(radius, 3);

	}

	void printCharacteristics() {

		super.printCharacteristics();

		System.out.println("Volume: " + getVolume());
	}
}
