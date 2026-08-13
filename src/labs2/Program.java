package labs2;

import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter your Mark: ");
		int mark = scanner.nextInt();
		
		if (mark < 1 || mark > 100) {
			System.out.println("Error: marks must be between 1..100");
		} else if (mark < 50) {
			System.out.println("Fail");
		} else if (mark <= 60) {
			System.out.println("Pass");
		} else if (mark <= 70) {
			System.out.println("Merit");
		} else {
			System.out.println("Disctinction");
		}
		
		scanner.close();
	}

}