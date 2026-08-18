package lab3B;

public class Vehicle {
	int lane, distanceTravelled, speed;
	private static int count = 0;

	RegistrationPlate registrationPlate;

	public Vehicle(int speed, int lane) {
	    this.speed = speed;
	    this.lane = lane;
	    registrationPlate = RegistrationPlateFactory.getNextRegistrationPlate();
	    
	    count++;
	}
	
	void accelerate(int amount) {
		speed += amount;
		
		if (speed > 200) {
			speed = 200;
		}
		distanceTravelled += amount;
	}

	void brake(int amount) {
		if (speed >= 0) {
			speed -= amount;
		}
	}
	
	public static int getCount() {
	    return count;
	}
	
	String getDetails() {
		return "Speed: " + speed + ", Lane: " + lane + ", Distance Travelled: " + distanceTravelled + ", Plate: " + registrationPlate.getNumber();
	}
}