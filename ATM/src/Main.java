class BankAccount {
    private double balance = 10000;

    public synchronized void withdraw(String user, double amount) {
        System.out.println(user + " wants to withdraw $" + amount);

        if (balance >= amount) {
            balance -= amount;
            System.out.println(user + " - Success! Balance: $" + balance);
        } else {
            System.out.println(user + " - Failed! Insufficient funds.");
        }
    }
}

class ATMUser extends Thread {
    private BankAccount account;
    private String name;
    private double amount;

    public ATMUser(String name, BankAccount account, double amount) {
        this.name = name;
        this.account = account;
        this.amount = amount;
    }

    public void run() {
        account.withdraw(name, amount);
    }
}

public class Main {
    public static void main(String[] args) throws InterruptedException {
        BankAccount account = new BankAccount();

        ATMUser user1 = new ATMUser("User-1", account, 6000);
        ATMUser user2 = new ATMUser("User-2", account, 7000);

        user1.start();
        user2.start();

        user1.join();
        user2.join();
    }
}