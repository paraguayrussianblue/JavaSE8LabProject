package workshop.account.entity;

import workshop.account.exception.InsufficientBalanceException;

public class Account {
    private static final int INITIAL_BALANCE = 0;

    private String custID;
    private String acctID;
    private int balance = INITIAL_BALANCE;

    public Account() {
    }

    public Account(String custID, String acctID, int balance) {
        this.custID = custID;
        this.acctID = acctID;
        this.balance = balance;
    }

    //getter
    public String getCustID() {
        return custID;
    }

    public String getAcctID() {
        return acctID;
    }

    public int getBalance() {
        return balance;
    }

    //setter
    public void setCustID(String custID) {
        this.custID = custID;
    }

    public void setAcctID(String acctID) {
        this.acctID = acctID;
    }

    //deposit and withdrawal
    public void deposit(int amount) {
        balance += amount;
    }

    public void withdraw(int amount) throws InsufficientBalanceException {
        if(balance < amount){
            throw new InsufficientBalanceException("Not enough balance. Current balance: ", balance);
        }
        balance -= amount;
    }

    @Override
    public String toString() {
        return "Customer ID:" + custID + "\n" + "Account ID: " + acctID + "\n" + "Balance: " + balance;
    }
}
