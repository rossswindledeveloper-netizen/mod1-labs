package lab6;

import java.util.ArrayList;
import java.util.Random;

public class ProgramStep2 {

	public static void main(String[] args) {

		ArrayList<Vehicle> vehicles = new ArrayList<>();

		// Step 17 - all start at speed 0, in lanes 1, 2 and 3
		try {
			vehicles.add(new Vehicle(0, 1));
			vehicles.add(new Vehicle(0, 2));
			vehicles.add(new Vehicle(0, 3));
			vehicles.add(new Vehicle(0, 4));
			vehicles.add(new Vehicle(0, 5));
			vehicles.add(new Vehicle(0, 6));
			vehicles.add(new Vehicle(0, 7));
			vehicles.add(new Vehicle(0, 8));
			vehicles.add(new Vehicle(0, 9));
			vehicles.add(new Vehicle(0, 10));
			vehicles.add(new Vehicle(0, 11));
			vehicles.add(new Vehicle(0, 12));

		} catch (IllegalStateException e) {
			System.out.println(e.getMessage());
		}
		Random rand = new Random();

		while (vehicles.get(0).distanceTravelled <= 1000 && vehicles.get(1).distanceTravelled <= 1000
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