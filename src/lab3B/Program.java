package lab3B;

import java.util.ArrayList;
import java.util.Random;

public class Program {

	public static void main(String[] args) {

	    ArrayList<Vehicle> vehicles = new ArrayList<>();

	    // Step 17 - all start at speed 0, in lanes 1, 2 and 3
	    vehicles.add(new Vehicle(0, 1));
	    vehicles.add(new Vehicle(0, 2));
	    vehicles.add(new Vehicle(0, 3));

	    Random rand = new Random();

	    // Step 18 - continue until one vehicle travels more than 1000
	    while (vehicles.get(0).distanceTravelled <= 1000
	            && vehicles.get(1).distanceTravelled <= 1000
	            && vehicles.get(2).distanceTravelled <= 1000) {

	        for (Vehicle vehicle : vehicles) {

	            int n = rand.nextInt(10) + 1;

	            vehicle.accelerate(n);

	            // Step 19
	            System.out.println(vehicle.getDetails());
	        }
	    }

	    System.out.println("Number of vehicles created: " + Vehicle.getCount());
	}
}