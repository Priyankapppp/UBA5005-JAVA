// Base Account class demonstrating method overloading
class Account {
    protected String accountNumber;
    protected String accountHolder;
    protected double balance;

    Account(String accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
    }

    // Method overloading: deposit with different parameters
    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited $" + amount + " to account " + accountNumber);
    }

    void deposit(double amount, String description) {
        balance += amount;
        System.out.println("Deposited $" + amount + " (" + description + ") to account " + accountNumber);
    }

    void deposit(double amount, String description, String reference) {
        balance += amount;
        System.out.println("Deposited $" + amount + " (" + description + ") Ref: " + reference + " to account " + accountNumber);
    }

    // Method overloading: withdraw with different parameters
    boolean withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn $" + amount + " from account " + accountNumber);
            return true;
        } else {
            System.out.println("Insufficient funds in account " + accountNumber);
            return false;
        }
    }

    boolean withdraw(double amount, String purpose) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn $" + amount + " for " + purpose + " from account " + accountNumber);
            return true;
        } else {
            System.out.println("Insufficient funds for " + purpose + " in account " + accountNumber);
            return false;
        }
    }

    // Method to be overridden
    void displayAccountInfo() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: $" + balance);
    }

    // Method to be overridden
    double calculateInterest() {
        return 0.0; // Base account has no interest
    }

    double getBalance() {
        return balance;
    }
}

// Savings Account subclass demonstrating method overriding
class SavingsAccount extends Account {
    private double interestRate;

    SavingsAccount(String accountNumber, String accountHolder, double initialBalance, double interestRate) {
        super(accountNumber, accountHolder, initialBalance);
        this.interestRate = interestRate;
    }

    // Overriding calculateInterest method
    @Override
    double calculateInterest() {
        double interest = balance * interestRate / 100;
        System.out.println("Savings Account Interest: $" + interest);
        return interest;
    }

    // Overriding displayAccountInfo to include interest rate
    @Override
    void displayAccountInfo() {
        super.displayAccountInfo();
        System.out.println("Account Type: Savings");
        System.out.println("Interest Rate: " + interestRate + "%");
    }

    // Additional method specific to savings account
    void addMonthlyInterest() {
        double interest = calculateInterest();
        deposit(interest, "Monthly Interest");
    }
}

// Checking Account subclass demonstrating method overriding
class CheckingAccount extends Account {
    private double overdraftLimit;

    CheckingAccount(String accountNumber, String accountHolder, double initialBalance, double overdraftLimit) {
        super(accountNumber, accountHolder, initialBalance);
        this.overdraftLimit = overdraftLimit;
    }

    // Overriding withdraw method to allow overdraft
    @Override
    boolean withdraw(double amount) {
        if (balance + overdraftLimit >= amount) {
            balance -= amount;
            System.out.println("Withdrawn $" + amount + " from checking account " + accountNumber);
            if (balance < 0) {
                System.out.println("Account is overdrawn by $" + Math.abs(balance));
            }
            return true;
        } else {
            System.out.println("Withdrawal exceeds overdraft limit in account " + accountNumber);
            return false;
        }
    }

    // Overriding displayAccountInfo to include overdraft limit
    @Override
    void displayAccountInfo() {
        super.displayAccountInfo();
        System.out.println("Account Type: Checking");
        System.out.println("Overdraft Limit: $" + overdraftLimit);
    }
}

// Fixed Deposit Account subclass
class FixedDepositAccount extends Account {
    private int termMonths;
    private double fixedInterestRate;

    FixedDepositAccount(String accountNumber, String accountHolder, double initialBalance, int termMonths, double fixedInterestRate) {
        super(accountNumber, accountHolder, initialBalance);
        this.termMonths = termMonths;
        this.fixedInterestRate = fixedInterestRate;
    }

    // Overriding calculateInterest method
    @Override
    double calculateInterest() {
        double interest = balance * fixedInterestRate / 100 * termMonths / 12;
        System.out.println("Fixed Deposit Interest: $" + interest + " for " + termMonths + " months");
        return interest;
    }

    // Overriding withdraw method - no withdrawals allowed before maturity
    @Override
    boolean withdraw(double amount) {
        System.out.println("Cannot withdraw from Fixed Deposit before maturity. Term: " + termMonths + " months");
        return false;
    }

    // Overriding displayAccountInfo
    @Override
    void displayAccountInfo() {
        super.displayAccountInfo();
        System.out.println("Account Type: Fixed Deposit");
        System.out.println("Term: " + termMonths + " months");
        System.out.println("Fixed Interest Rate: " + fixedInterestRate + "%");
    }
}

// Main class to demonstrate the banking system
public class BankingSystem {
    public static void main(String[] args) {
        System.out.println("=== Banking System Demo ===\n");

        // Creating different account types
        SavingsAccount savings = new SavingsAccount("SAV001", "John Doe", 1000.0, 3.5);
        CheckingAccount checking = new CheckingAccount("CHK001", "Jane Smith", 500.0, 200.0);
        FixedDepositAccount fd = new FixedDepositAccount("FD001", "Bob Johnson", 5000.0, 12, 6.0);

        System.out.println("1. Method Overloading Examples:");
        System.out.println("-------------------------------");

        // Demonstrating method overloading in base Account class
        System.out.println("Basic deposit:");
        savings.deposit(200.0);

        System.out.println("\nDeposit with description:");
        savings.deposit(150.0, "Salary");

        System.out.println("\nDeposit with description and reference:");
        checking.deposit(300.0, "Transfer", "TXN12345");

        System.out.println("\nBasic withdrawal:");
        checking.withdraw(100.0);

        System.out.println("\nWithdrawal with purpose:");
        checking.withdraw(50.0, "Grocery shopping");

        System.out.println("\n2. Method Overriding Examples:");
        System.out.println("-------------------------------");

        // Demonstrating method overriding
        Account acc1 = new SavingsAccount("SAV002", "Alice Brown", 2000.0, 4.0);
        Account acc2 = new CheckingAccount("CHK002", "Charlie Wilson", 300.0, 150.0);
        Account acc3 = new FixedDepositAccount("FD002", "Diana Davis", 10000.0, 24, 7.0);

        System.out.println("Account Information:");
        acc1.displayAccountInfo();
        System.out.println();
        acc2.displayAccountInfo();
        System.out.println();
        acc3.displayAccountInfo();

        System.out.println("\nInterest Calculations:");
        acc1.calculateInterest();
        acc2.calculateInterest();
        acc3.calculateInterest();

        System.out.println("\n3. Complete Banking Operations:");
        System.out.println("-------------------------------");

        // Complete banking operations
        System.out.println("Savings Account Operations:");
        savings.displayAccountInfo();
        System.out.println();
        savings.addMonthlyInterest();
        savings.displayAccountInfo();

        System.out.println("\nChecking Account Operations:");
        checking.displayAccountInfo();
        System.out.println();
        checking.withdraw(650.0); // This will use overdraft
        checking.displayAccountInfo();

        System.out.println("\nFixed Deposit Account Operations:");
        fd.displayAccountInfo();
        System.out.println();
        fd.withdraw(1000.0); // This should fail
        fd.calculateInterest();
    }
}