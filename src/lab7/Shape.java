package lab7;

import java.awt.Color;
import java.awt.Point;

public class Shape {

	Color colour;
	Point position;

	Color getColour() {
		return colour;
	}

	Point getPosition() {
		return position;
	}

	void setColour(Color colour) {
		this.colour = colour;
	}

	void setPosition(Point position) {
		this.position = position;
	}

	public Shape(Color colour, Point position) {
		this.colour = colour;
		this.position = position;
	}

	String getCharacteristics() {
		return "Colour: " + colour + "\nPosition: " + position;
	}
}
