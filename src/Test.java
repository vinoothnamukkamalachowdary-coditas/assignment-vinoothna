/**3.Problem: Write a program to simulate a bank account system where multiple threads
 can deposit and withdraw money. Ensure that the balance updates correctly when
 multiple transactions happen concurrently.
 Objective: Understand how to use the synchronized keyword to avoid race conditions
 and ensure thread safety.**/

class BankAccount {

    static int balance = 1000;

    synchronized static void deposit(int amount) {
        balance += amount;
        System.out.println("Amount successfully deposited. New balance: " + balance);
    }

    synchronized static void withdraw(int amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Amount successfully withdrawn. Remaining balance: " + balance);
        } else {
            System.out.println("Insufficient balance.");
        }
    }
}

public class Test extends Thread {
    String action;
    int amount;

    Test(String action, int amount) {
        this.action = action;
        this.amount = amount;
    }

    @Override
    public void run() {
        if (action.equals("deposit")) {
            BankAccount.deposit(amount);
        } else if (action.equals("withdraw")) {
            BankAccount.withdraw(amount);
        }
    }

    public static void main(String[] args) {
        // Creating threads that act on the shared BankAccount
        Test b1 = new Test("deposit", 1000);
        Test b2 = new Test("withdraw", 500);

        b1.start();
        b2.start();
    }
}
