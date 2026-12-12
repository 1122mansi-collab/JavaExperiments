package JavaExperiments;

class BankAccount {

    int balance = 1000;

    synchronized void deposit(int amount) {
        balance = balance + amount;
        System.out.println(Thread.currentThread().getName()
                + " deposited: " + amount);
        System.out.println("Balance: " + balance);
    }

    synchronized void withdraw(int amount) {
        if (balance >= amount) {
            balance = balance - amount;
            System.out.println(Thread.currentThread().getName()
                    + " withdrew: " + amount);
            System.out.println("Balance: " + balance);
        } else {
            System.out.println("Insufficient balance!");
        }
    }
}

class BankingThread extends Thread {

    BankAccount account;
    int amount;
    String operation;

    BankingThread(String name, int priority,
                  BankAccount account, String operation, int amount) {

        super(name);
        this.account = account;
        this.operation = operation;
        this.amount = amount;

        setPriority(priority);
    }

    public void run() {

        System.out.println("\nThread Name: " + getName());
        System.out.println("Thread Priority: " + getPriority());

        if (operation.equals("deposit")) {
            account.deposit(amount);
        } else {
            account.withdraw(amount);
        }
    }
}

public class BankingTransaction {

    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        BankingThread t1 = new BankingThread(
                "Deposit-Thread", 5, account, "deposit", 300);

        BankingThread t2 = new BankingThread(
                "Withdraw-Thread", 7, account, "withdraw", 500);

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("\nFinal Balance: " + account.balance);
    }
}

