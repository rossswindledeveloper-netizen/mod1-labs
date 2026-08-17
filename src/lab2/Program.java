package lab2;

public class Program {

	public static void main(String[] args) {
		
		AccountDetails[] accounts = new AccountDetails[3];
		accounts[0] = new AccountDetails(30, "Ross", 250);
		accounts[1] = new AccountDetails(100, "Craig", 100);
		accounts[2] = new AccountDetails(50, "Mary", 1000);
		
		for (AccountDetails displaydetails  : accounts) {
			System.out.println(displaydetails.getDetails());
		}
		
	}

}
