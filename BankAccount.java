class BankAccount {
    // Attributes
    protected String accountNumber;
    protected String accountHolderName;
    protected double balance;

    // Constructor
    public BankAccount(String accountNumber, String accountHolderName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance;
    }

    // Method for depositing money
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.printf("\nDeposit of $%.2f successful. New balance: $%.2f", amount, balance);
        }
    }

    // Method for withdrawing money
    public boolean withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            System.out.printf("\nWithdrawal of $%.2f successful. New balance: $%.2f", amount, balance);
            return true;
        } else if (amount > 0) {
            System.out.println("\nWithdrawal failed: Insufficient balance.");
            return false;
        }
        return false;
    }

    // Method for checking the balance
    public double getBalance() {
        return balance;
    }

    public String getDetails() {
        return String.format("Account Holder: %s (%s), Balance: $%.2f",
                accountHolderName, accountNumber, balance);
    }
}

// Subclass for SavingsAccount
class SavingsAccount extends BankAccount {
    // New Attribute
    private double interestRate; // e.g., 0.05 for 5%

    // Constructor
    public SavingsAccount(String accountNumber, String accountHolderName, double initialBalance, double interestRate) {
        super(accountNumber, accountHolderName, initialBalance);
        this.interestRate = interestRate;
    }

    // New Method to apply interest
    public void applyInterest() {
        double interest = balance * interestRate;
        balance += interest;
        System.out.printf("\nInterest applied (%.2f%%). Interest earned: $%.2f. New balance: $%.2f",
                interestRate * 100, interest, balance);
    }
}

// 
