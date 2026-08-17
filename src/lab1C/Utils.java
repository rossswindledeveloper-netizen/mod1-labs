package lab1C;

import java.util.Scanner;

public class Utils {

	private final Scanner s = new Scanner(System.in);
	
    public int getInt(String prompt) {
        System.out.print(prompt);

        int value = s.nextInt();
        s.nextLine();

        return value;
    }

    public String getString(String prompt) {
        System.out.print(prompt);

        return s.nextLine();
    }

}
