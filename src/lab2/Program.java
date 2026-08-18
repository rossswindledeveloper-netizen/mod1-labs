package lab2;

public class Program {

	public static void main(String[] args) {

	    AccountDetails myAccount = new AccountDetails(1, "Ross", 100);

	    myAccount.AddInterest();

	    System.out.println(myAccount.getDetails());

	    AccountDetails partnerAccount = myAccount;

	    partnerAccount.AddInterest();

	    System.out.println(myAccount.getDetails());
	}

}
