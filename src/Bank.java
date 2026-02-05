//4. Create a class BankAccount with: -
//        A private variable balance
//        An inner class Transaction that can: -
//        Deposit money
//        Withdraw money
//        Demonstrate how the inner class accesses private members of the outer class.

class BankAccount {
    private double balance = 1000;

    class Transaction {
        void deposit(double amt) {
            balance += amt;
        }

        void withdraw(double amt) {
            balance -= amt;
        }
    }

    void showBalance() {
        System.out.println("Balance: " + balance);
    }
}

public class Bank {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount();
        BankAccount.Transaction t = acc.new Transaction();

        t.deposit(500);
        t.withdraw(200);
        acc.showBalance();
    }
}