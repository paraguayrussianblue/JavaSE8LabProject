package workshop.account.control;

import workshop.account.entity.Account;

public class AccountTest {
    public static void main(String[] args){
        Account account1 = new Account();
        //using setter
        account1.setCustID("A1100");
        account1.setAcctID("221-22-3477");
        account1.deposit(10000);

        System.out.println("Customer ID: " + account1.getCustID());
        System.out.println("Account ID: " + account1.getAcctID());
        System.out.println("Current Balance: " + account1.getBalance());

        //using parameterized constructor
        Account account2 = new Account("A2100", "221-22-4577", 10000);
        //using overridden tostring() method
        System.out.println(account2);
    }
}