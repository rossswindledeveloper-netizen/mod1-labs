package lab1D;

import java.util.Scanner;

public class Grades {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		String[] students = new String[5];
		int[] marks = new int[5];
		
		// Fill in the Arrays
		for (int i = 0; i < students.length; i++) 
		{
			System.out.println("Enter your Name: ");
			students[i] = scanner.nextLine();
			
			System.out.println("Enter your Mark: ");
			marks[i] = scanner.nextInt();
			
			scanner.nextLine(); //consume the leftover Enter/newline
		}
		
		
		// Work out and display each student's grade
		for (int i = 0; i < marks.length; i++) 
		{
			String grade = getGrade(marks[i]);
			
			System.out.println(students[i] + " - " + marks[i] + " - " + grade);
		}
		scanner.close();
	}
	
	public static String getGrade(int mark) {
			
			if (mark < 1 || mark > 100) {
				return("Error: marks must be between 1..100");
			} else if (mark < 50) {
				return("Fail");
			} else if (mark <= 60) {
				return("Pass");
			} else if (mark <= 70) {
				return("Merit");
			} else {
				return("Disctinction");
			}
		}	

}
