package lab2;

public class AccountDetails {
	
	private int id;
	private String owner;
	private double balance;
	
	public AccountDetails (int id, String owner, double balance) {
		this.id = id;
		this.owner = owner;
		this.balance = balance;
	}

	public void deposit(double amount) {
		if (amount < 0) 
		{
			System.out.println("Error, you cannot deposit a negative amount!");
		} else {
			balance += amount;
		}
	}
	public void withdraw(double amount) {
		if (amount > balance || amount < 0) 
		{
			System.out.println("Error, you lack the available funds!");
		} else {
			balance -= amount;
		}
	}
	
	public String getDetails() {
		String accountInfo = ("ID: " + id + ", " + "Owner: " + owner + ", " + "Balance: £" + balance);
		return accountInfo;
	}
	
	public void AddInterest() {
		balance += balance * 0.025;
	}
}
