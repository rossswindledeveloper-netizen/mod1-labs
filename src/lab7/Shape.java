package lab7;

import java.awt.Color;
import java.awt.Point;

public abstract class Shape {

    Color colour;
    Point position;

    public Shape(Color colour, Point position) {
        this.colour = colour;
        this.position = position;
    }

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

    String getCharacteristics() {
        return "Colour: " + colour + "\nPosition: " + position;
    }
}