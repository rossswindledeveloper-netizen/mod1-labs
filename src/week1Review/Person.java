package week1Review;

public class Person {

    String name;

    String email;

    public Person(String name, String email) {

        this.name = name;

        this.email = email;

    }

    String getDetails() {

        return "Name: " + name + "\nE-mail: " + email;

    }

}