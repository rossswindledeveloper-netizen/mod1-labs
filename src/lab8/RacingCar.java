package lab8;

public class RacingCar extends Car {

	String driver;
	int turboFactor;

	public RacingCar(String model, double speed, String driver, int turboFactor) {

		super(model, speed);

		this.driver = driver;
		this.turboFactor = turboFactor;
	}

	String getDriver() {

		return driver;
	}

	void setDriver(String driver) {

		this.driver = driver;
	}

	int getTurboFactor() {

		return turboFactor;
	}

	void setTurboFactor(int turboFactor) {

		this.turboFactor = turboFactor;
	}

	@Override
	void accelerate(int seconds) {

		super.accelerate(seconds);

		speed *= turboFactor;
	}
}