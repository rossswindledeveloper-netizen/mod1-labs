package lab1D;

public class Investment {

	public static void main(String[] args) {
		account();
	}

	public static void account() {

	    double initialMoney = 100.0;
	    double currentMoney = initialMoney;
	    double interestRate = 0.05;
	    int years = 0;

	    while (currentMoney < initialMoney * 2) {
	        currentMoney = currentMoney + (currentMoney * interestRate);
	        years++;
	    }

	    System.out.println("It takes " + years + " years to double your money.");
	}
}
