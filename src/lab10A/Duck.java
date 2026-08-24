package lab10A;

public class Duck extends Bird implements Flyable, Swimmable {

	public Duck(String name) {

		super(name);
	}

	@Override
	public void makeNest() {

		System.out.println(getName() + " makes a nest from grass and leaves.");
	}

	@Override
	public void move() {
	    System.out.println(getName() + " is moving like a Duck.");
	}

	@Override
	public void swim() {
	    System.out.println(getName() + " is swimming like a Duck.");
	}

	@Override
	public void fly() {
	    System.out.println(getName() + " is flying like a Duck.");
	}
}