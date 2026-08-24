package lab8;

public class Car {

	String model;
	double speed;

	public Car(String model, double speed) {

		this.model = model;
		this.speed = speed;
	}

	String getModel() {

		return model;
	}

	void setModel(String model) {

		this.model = model;
	}

	double getSpeed() {

		return speed;
	}

	void setSpeed(double speed) {

		this.speed = speed;
	}

	void getToSixty() {

		speed = 60;
	}

	void accelerate(int seconds) {

		speed += (5 * seconds);
	}
}