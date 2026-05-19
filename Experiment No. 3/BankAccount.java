/*
Write a Java program to create a class known as "BankAccount" with methods called
deposit() and withdraw(). Create a subclass called SavingsAccount that overrides the
withdraw() method to prevent withdrawals if the account balance falls below one hundred
*/

class Account {
    protected double balance;

    Account(double balance) {
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }

    double getBalance() {
        return balance;
    }
}

class SavingsAccount extends Account {

    SavingsAccount(double balance) {
        super(balance);
    }

    void withdraw(double amount) {
        if (amount > 0 && balance - amount >= 100) {
            balance -= amount;
        } else {
            System.out.println("Withdrawal denied. Minimum balance of 100 required.");
        }
    }
}

public class BankAccount {
    public static void main(String[] args) {
        SavingsAccount sa = new SavingsAccount(500);
        sa.withdraw(350);
        System.out.println(sa.getBalance());
        sa.withdraw(100);
        System.out.println(sa.getBalance());
    }
}
