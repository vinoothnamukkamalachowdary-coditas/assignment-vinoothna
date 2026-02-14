/**4.Problem: Implement a program where two separate objects represent two accounts,
 and you need to transfer money between them. Use different locks for each account to
 ensure thread safety without causing deadlocks.
 Objective: Learn how to manage multiple locks and avoid deadlocks in concurrent
 systems.**/

import java.util.concurrent.locks.ReentrantLock;

class Account {

    private int balance;
    private ReentrantLock lock = new ReentrantLock();

    public Account(int balance) {
        this.balance = balance;
    }

    public void transfer(Account target, int amount) {

        lock.lock();

        try {
            if (balance >= amount) {

                balance = balance - amount;

                target.deposit(amount);

                System.out.println(
                        Thread.currentThread().getName() +
                                " transferred " + amount
                );

            } else {
                System.out.println("Insufficient Balance");
            }

        } finally {
            lock.unlock();   // unlock
        }
    }

    public void deposit(int amount) {
        lock.lock();
        try {
            balance = balance + amount;
        } finally {
            lock.unlock();
        }
    }

    public int getBalance() {
        return balance;
    }
}

public class BankTransferTest {

    public static void main(String[] args) {

        Account acc1 = new Account(1000);
        Account acc2 = new Account(1000);

        Thread t1 = new Thread(() -> {
            acc1.transfer(acc2, 200);
        }, "Thread-1");

        Thread t2 = new Thread(() -> {
            acc2.transfer(acc1, 300);
        }, "Thread-2");

        t1.start();
        t2.start();
    }
}