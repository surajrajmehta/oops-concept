import java.util.ArrayList;


abstract class BankAccount {

    private String accountNumber;
    private String accountHolderName;
    protected double balance;


    public BankAccount(String accountNumber, String accountHolderName) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = 0.0;
    }


    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }


    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }


    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            System.out.println("Withdrawn: $" + amount);
        }
    }


    public abstract String getAccountDetails();
}


class SavingsAccount extends BankAccount {

    private double interestRate;

    public SavingsAccount(String accNo, String name, double interestRate) {
        super(accNo, name);
        this.interestRate = interestRate;
    }

    public void applyInterest() {
        double interest = balance * interestRate;
        balance += interest;
        System.out.println("Interest applied: $" + interest);
    }


    public String getAccountDetails() {
        return "Savings Account #" + getAccountNumber() +
                ", Balance: $" + balance +
                ", Rate: " + (interestRate * 100) + "%";
    }
}

class CheckingAccount extends BankAccount {

    private double overdraftLimit;

    public CheckingAccount(String accNo, String name, double overdraftLimit) {
        super(accNo, name);
        this.overdraftLimit = overdraftLimit;
    }


    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
        } else if (balance - amount < -overdraftLimit) {
            System.out.println("Overdraft limit exceeded.");
        } else {
            balance -= amount;
            if (balance < 0) {
                System.out.println("Overdraft used. Balance: $" + balance);
            } else {
                System.out.println("Withdrawn: $" + amount);
            }
        }
    }


    public String getAccountDetails() {
        return "Checking Account #" + getAccountNumber() +
                ", Balance: $" + balance +
                ", Limit: $" + overdraftLimit;
    }
}


public class BankManager {

    public static void main(String[] args) {


        ArrayList<BankAccount> accounts = new ArrayList<>();


        BankAccount savings = new SavingsAccount("12345", "Suraj", 0.02);
        BankAccount checking = new CheckingAccount("67890", "Raj", 500.0);


        accounts.add(savings);
        accounts.add(checking);


        System.out.println("=== Initial Account Details ===");
        for (BankAccount acc : accounts) {
            System.out.println(acc.getAccountDetails());
        }


        System.out.println("\n=== Transactions ===");
        savings.deposit(200);
        checking.withdraw(100);


        if (savings instanceof SavingsAccount) {
            ((SavingsAccount) savings).applyInterest();
        }


        System.out.println("\n=== Final Account Details ===");
        for (BankAccount acc : accounts) {
            System.out.println(acc.getAccountDetails());
        }
    }
}
