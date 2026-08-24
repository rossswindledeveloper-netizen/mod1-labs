package lab10A;

public abstract class Animal implements Movable {

    protected AnimalType animalType;

    private String name;

    public Animal(String name) {

        this.name = name;
    }

    public String getName() {

        return name;
    }
}