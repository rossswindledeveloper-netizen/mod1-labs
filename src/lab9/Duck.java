package lab9;

public class Duck extends Bird {

    public Duck(String name) {

        super(name);
    }

    @Override
    public void makeNest() {

        System.out.println(getName() + " makes a nest from grass and leaves.");
    }
}