package lab10A;


public class Fish extends Animal implements Swimmable {

    public Fish(String name) {

        super(name);

        animalType = AnimalType.Fish;
    }

    public void swim() {

        System.out.println(getName() + " is swimming.");
    }
    
    @Override
    public void move() {
    	System.out.println(getName() + " moves through the water like a Fish. ");
    }
    
}