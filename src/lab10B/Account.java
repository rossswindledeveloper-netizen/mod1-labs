package lab10B;

public class Account implements Comparable<Account>{

	int id;
	double balance;
	String owner;

	public Account(int id, double balance, String owner) {
		this.id = id;
		this.balance = balance;
		this.owner = owner;
	}

	void withdraw(double amount) {
		if (amount > balance) {
			throw new IllegalArgumentException("You have attempted to withdraw: £" + amount + " but you cannot go into Overdraft");
		}
		balance -= amount;
		System.out.println("You have now withdrawn: £" + amount);
	}

	void deposit(double amount) {
		System.out.println("You have now deposited: £" + amount);
		balance += amount;
	}

	void close() {
		System.out.println("Account " + id + " is now closed!");// Just display a message like ‘account 123 is closed’ where
															// 123 is the ID.
	}

	String getDetails() {
		return ("Id: " + id + ", Balance: £" + balance + ", Owner: " + owner);
	}

	@Override
	public int compareTo(Account other) {
		return(int)(this.balance - other.balance);
	}

}
