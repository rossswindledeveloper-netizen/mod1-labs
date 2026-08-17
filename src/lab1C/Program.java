package lab1C;

public class Program {

    public static void main(String[] args) {

        theLunchQueue("Welcome to our Restaurant!");
    }

    public static void theLunchQueue(String greeting) {
    	System.out.println(greeting);
    	Utils utils = new Utils();

        String mainCourse = utils.getString("What main dish would you like (Fish, Burgers or veg)? ");

        int roastPotatoes = utils.getInt("How many roast potatoes would you like? ");

        int brusselSprouts = utils.getInt("How many Brussel Sprouts would you like? ");

        System.out.println(
                "Hello, your lunch is " + mainCourse
                + " with " + roastPotatoes
                + " roast potatoes and " + brusselSprouts
                + " Brussel sprouts."
        );
    }
    
    
}