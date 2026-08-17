package lab1D;

import java.util.Scanner;

public class GradesTest {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		String[] students = new String[5];
		int[] marks = new int[5];

		// Fill in the Arrays
		for (int i = 0; i < students.length; i++) {
			System.out.println("Enter your Name: ");
			students[i] = scanner.nextLine();

			for (;;) {

				System.out.println("Enter your Mark: ");
				marks[i] = scanner.nextInt();

				if (marks[i] < 1 || marks[i] > 100) // Catch any wrongful inputs early
				{
					System.out.println("Error: marks must be between 1..100");
					System.out.println("Please now enter a valid Mark: ");
					marks[i] = scanner.nextInt();
				} else {
					break;
				}
			}
		}

		// Work out and display each student's grade
		for (int i = 0; i < marks.length; i++) {
			String grade = getGrade(marks[i]);

			System.out.println(students[i] + " - " + marks[i] + " - " + grade);
		}
		scanner.close();
	}

	public static String getGrade(int mark) {

		if (mark < 50) {
			return ("Fail");
		} else if (mark <= 60) {
			return ("Pass");
		} else if (mark <= 70) {
			return ("Merit");
		} else {
			return ("Disctinction");
		}
	}

}
