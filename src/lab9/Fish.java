package lab9;

public class Fish extends Animal {

    public Fish(String name) {

        super(name);

        animalType = AnimalType.Fish;
    }

    public void swim() {

        System.out.println(getName() + " is swimming.");
    }
}