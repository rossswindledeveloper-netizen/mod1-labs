package lab8;

public class Program {

	public static void main(String[] args) {

		Car[] cars = {

				new Car("Ford", 30),

				new Car("Toyota", 50),

				new RacingCar("Red Bull Racing", 120, "Max Verstappen", 3),

				new RacingCar("Ferrari", 140, "Lewis Hamilton", 5)

		};

		processCars(cars);
	}

	static void processCars(Car[] cars) {

		for (Car car : cars) {

			car.getToSixty();

			car.accelerate(2);

			if (car instanceof RacingCar) {

				RacingCar racingCar = (RacingCar) car;

				System.out.println("Model: " + racingCar.model + "\nSpeed: " + racingCar.speed + "\nDriver: "
						+ racingCar.driver + "\nTurbo Factor: " + racingCar.turboFactor);

			} else {

				System.out.println("Model: " + car.model + "\nSpeed: " + car.speed);
			}

			System.out.println();
		}
	}
}