//HHHYYUUUUU                                                N   KKKKKKKKKKKKKKKKKKKKKKKKL ...././      import java.util.Scanner;
public class bank{
    String name;
    int accountNumber;
    double balance;
    //create a account
    void createAccount(String name, int accountNumber, double balance){
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    //deposit money
    void deposit(double amount){
        balance += amount;
        System.out.println("Deposited: " + amount);
    }
    //withdraw money
    void withdraw(double amount){
        if(balance >= amount){
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance");
        }
    }
    void displayBalance(){
        System.out.println("Account Holder: " + name);
        System.out.println("Account Number: " + accountNumber);

        System.out.println("Current Balance: " + balance);

    }
    public static void main(String[] args){
        bank myAccount = new bank();
        myAccount.createAccount("John Doe", 123456, 1000.0);
        myAccount.displayBalance();
        myAccount.deposit(500.0);
        myAccount.displayBalance();
        myAccount.withdraw(200.0);
        myAccount.displayBalance();
    }   
}
