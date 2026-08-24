package lab10B;

import java.util.ArrayList;
import java.util.Collections;

public class Program {

    public static void main(String[] args) {

        ArrayList<Account> accounts = new ArrayList<>();

        accounts.add(new Account(100, 1000, "Bob"));
        accounts.add(new Account(500, 3000, "Linda"));
        accounts.add(new Account(300, 2000, "David"));

        Collections.sort(accounts);

        for (Account account : accounts) {

            System.out.println(account.getDetails());
        }
    }
}