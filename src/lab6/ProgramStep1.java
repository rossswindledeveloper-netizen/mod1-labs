package lab6;

import java.io.*;

public class ProgramStep1 {

	public static void main(String[] args) {
		Account account1 = new Account(120, 100, "Ross");

		System.out.println(account1.getDetails());

		account1.withdraw(50);
		try {
			account1.withdraw(60);
		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());
			System.out.println(account1.getDetails());
		} finally {
			account1.close();
		}
		
		try {

		    log("Testing the log");

		} catch (IOException e) {
			System.out.println(e.getMessage());
		}

	}
	
	private static void log(String msg) throws IOException {
		File file = new File("log45.txt");
		FileReader fr = new FileReader(file);
		int c = fr.read(); 	// try to read a single
		fr.close();
	}


}
