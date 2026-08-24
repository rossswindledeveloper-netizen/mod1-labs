package lab9;

public abstract class Animal {

    protected AnimalType animalType;

    private String name;

    public Animal(String name) {

        this.name = name;
    }

    public String getName() {

        return name;
    }
}