package workshop.account.control;

import workshop.account.entity.Account;
import workshop.account.exception.InsufficientBalanceException;

public class AccountTest {
    public static void main(String[] args) {
        Account account = new Account("A1100", "221-22-3477", 100000);
        try {
            System.out.println(account);

            account.deposit(10000);
            System.out.println("Balance: " + account.getBalance());

            account.withdraw(20000);
            System.out.println("Balance: " + account.getBalance());

            //should throw InsufficientBalanceException
            account.withdraw(200000);
            System.out.println("Balance: " + account.getBalance());
        } catch (InsufficientBalanceException e) {
            System.err.println(e.getMessage() + e.getCurrentBalance());
        }
    }
}