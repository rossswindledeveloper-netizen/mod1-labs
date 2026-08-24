package lab10A;

import java.util.ArrayList;

public class Program {

    public static void main(String[] args) {

        ArrayList<Animal> animals = new ArrayList<>();

        animals.add(new Fish("Nemo"));

        animals.add(new Duck("Donald"));

        animals.add(new Penguin("Pingu"));

        for (Animal animal : animals) {

            System.out.println(
                    "Name: " + animal.getName()
                    + ", Type: " + animal.animalType
            );
            
            animal.move();
            
            if (animal instanceof Swimmable) {
            	Swimmable swimmer = (Swimmable) animal;
            	swimmer.swim();
            }
            
            if (animal instanceof Flyable) {

                Flyable flyer = (Flyable) animal;

                flyer.fly();
            }

            if (animal instanceof Bird) {

                Bird bird = (Bird) animal;
                

                bird.makeNest();
            }

            System.out.println();
            
        }
    }
}