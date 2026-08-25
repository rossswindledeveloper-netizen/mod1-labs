package lab12;

import java.io.IOException;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import com.google.gson.Gson;

import java.nio.file.Files;
import java.nio.file.Paths;

public class Program {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		String[] courses = readCSV("src/course.txt");
		String[] trainers = readCSV("src/trainer.txt");
		FileWriter fw = new FileWriter("trainersAndCourses.txt", true);
		PrintWriter pw = new PrintWriter(fw);

		for (String course : courses) {
			pw.print(course + " ");
		}

		pw.println();

		for (String trainer : trainers) {
			pw.print(trainer + " ");
		}

		pw.println();

		pw.close();

		Gson gson = new Gson();

		String fileName = "src/customers.json";
		String content = new String(Files.readAllBytes(Paths.get(fileName)));
		Customer[] customers = gson.fromJson(content, Customer[].class);
		for (Customer customer : customers) {

		    System.out.println(customer.CustomerID);
		}
		
		int[] nos = {1, 3, 5, 7, 9};

		String res = gson.toJson(nos);

		System.out.println(res);
		
		String[] names = {"Bob", "Fred", "Wilma"};

		res = gson.toJson(names);

		System.out.println(res);
		
		Student[] students = {

			    new Student("Bob", 21),
			    new Student("Fred", 32),
			    new Student("Wilma", 26)

			};

			res = gson.toJson(students);

			System.out.println(res);
	}

	private static String[] readCSV(String inFile) throws IOException {
		FileReader fr = new FileReader(inFile);
		BufferedReader br = new BufferedReader(fr);
		String line = br.readLine();
		br.close();
		return line.split(",");
	}

}
