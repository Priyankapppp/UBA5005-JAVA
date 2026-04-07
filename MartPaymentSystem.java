// Base Payment class demonstrating method overloading
class Payment {
    // Method overloading: same method name, different parameters
    void processPayment(double amount) {
        System.out.println("Processing payment of $" + amount);
    }

    void processPayment(double amount, String currency) {
        System.out.println("Processing payment of $" + amount + " in " + currency);
    }

    void processPayment(double amount, String currency, String method) {
        System.out.println("Processing " + method + " payment of $" + amount + " in " + currency);
    }

    // Method to be overridden
    void confirmPayment() {
        System.out.println("Payment confirmed via base system");
    }
}

// Credit Card Payment subclass demonstrating method overriding
class CreditCardPayment extends Payment {
    private String cardNumber;
    private String expiryDate;

    CreditCardPayment(String cardNumber, String expiryDate) {
        this.cardNumber = cardNumber;
        this.expiryDate = expiryDate;
    }

    // Overriding the confirmPayment method
    @Override
    void confirmPayment() {
        System.out.println("Credit card payment confirmed. Card: " + cardNumber.substring(cardNumber.length()-4));
    }

    // Additional overloaded method specific to credit card
    void processPayment(double amount, int installments) {
        System.out.println("Processing credit card payment of $" + amount + " in " + installments + " installments");
    }
}

// Cash Payment subclass demonstrating method overriding
class CashPayment extends Payment {
    // Overriding the confirmPayment method
    @Override
    void confirmPayment() {
        System.out.println("Cash payment confirmed. Change given if applicable.");
    }
}

// Digital Wallet Payment subclass
class DigitalWalletPayment extends Payment {
    private String walletId;

    DigitalWalletPayment(String walletId) {
        this.walletId = walletId;
    }

    // Overriding the confirmPayment method
    @Override
    void confirmPayment() {
        System.out.println("Digital wallet payment confirmed for wallet: " + walletId);
    }

    // Overloaded method for digital wallet
    void processPayment(double amount, String promoCode) {
        System.out.println("Processing digital wallet payment of $" + amount + " with promo code: " + promoCode);
    }
}

// Main class to demonstrate the mart payment system
public class MartPaymentSystem {
    public static void main(String[] args) {
        System.out.println("=== Mart Payment System Demo ===\n");

        // Creating different payment objects
        Payment generalPayment = new Payment();
        CreditCardPayment cardPayment = new CreditCardPayment("1234567890123456", "12/25");
        CashPayment cashPayment = new CashPayment();
        DigitalWalletPayment walletPayment = new DigitalWalletPayment("user123@wallet");

        System.out.println("1. Method Overloading Examples:");
        System.out.println("------------------------------");

        // Demonstrating method overloading in base class
        generalPayment.processPayment(50.0);
        generalPayment.processPayment(50.0, "USD");
        generalPayment.processPayment(50.0, "USD", "Online");

        // Demonstrating method overloading in subclass
        cardPayment.processPayment(100.0, 3); // Credit card specific overloading

        System.out.println("\n2. Method Overriding Examples:");
        System.out.println("------------------------------");

        // Demonstrating method overriding
        Payment payment1 = new CreditCardPayment("9876543210987654", "06/26");
        Payment payment2 = new CashPayment();
        Payment payment3 = new DigitalWalletPayment("john@paywallet");

        payment1.confirmPayment(); // Calls CreditCardPayment's overridden method
        payment2.confirmPayment(); // Calls CashPayment's overridden method
        payment3.confirmPayment(); // Calls DigitalWalletPayment's overridden method

        System.out.println("\n3. Complete Transaction Examples:");
        System.out.println("---------------------------------");

        // Complete transaction with credit card
        System.out.println("Credit Card Transaction:");
        cardPayment.processPayment(75.50, "USD", "Credit Card");
        cardPayment.confirmPayment();

        // Complete transaction with digital wallet
        System.out.println("\nDigital Wallet Transaction:");
        walletPayment.processPayment(25.0, "DISCOUNT10");
        walletPayment.confirmPayment();
    }
}