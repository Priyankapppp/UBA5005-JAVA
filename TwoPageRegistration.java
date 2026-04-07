import java.util.Scanner;

public class TwoPageRegistration {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Two-Page Registration Form");
        System.out.println("==========================");

        // Page 1: Basic Information
        String[] page1Data = collectPage1Data();

        // Page 2: Contact Information
        String[] page2Data = collectPage2Data();

        // Validate all data
        boolean isValid = validateData(page1Data, page2Data);

        if (isValid) {
            System.out.println("Successfully registered!");
            displaySummary(page1Data, page2Data);
        } else {
            System.out.println("Registration failed. Please try again.");
        }

        scanner.close();
    }

    // Method for collecting Page 1 data
    public static String[] collectPage1Data() {
        System.out.println("\nPage 1: Basic Information");
        System.out.println("-------------------------");

        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        scanner.nextLine(); // consume newline

        System.out.print("Enter register number: ");
        String registerNumber = scanner.nextLine();

        return new String[]{name, String.valueOf(age), registerNumber};
    }

    // Method for collecting Page 2 data
    public static String[] collectPage2Data() {
        System.out.println("\nPage 2: Contact Information");
        System.out.println("---------------------------");

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        return new String[]{email, password};
    }

    // Method for validating all data
    public static boolean validateData(String[] page1Data, String[] page2Data) {
        String name = page1Data[0];
        int age = Integer.parseInt(page1Data[1]);
        String registerNumber = page1Data[2];
        String email = page2Data[0];
        String password = page2Data[1];

        boolean isValid = true;
        String errorMessage = "";

        if (name.isEmpty()) {
            isValid = false;
            errorMessage += "Name cannot be empty.\n";
        }

        if (age <= 0 || age > 120) {
            isValid = false;
            errorMessage += "Age must be between 1 and 120.\n";
        }

        if (registerNumber.trim().isEmpty()) {
            isValid = false;
            errorMessage += "Register number cannot be empty.\n";
        }

        if (!email.contains("@") || !email.contains(".")) {
            isValid = false;
            errorMessage += "Invalid email format.\n";
        }

        if (password.length() != 6) {
            isValid = false;
            errorMessage += "Password must be exactly 6 characters long.\n";
        }

        if (!isValid) {
            System.out.println("Validation errors:");
            System.out.println(errorMessage);
        }

        return isValid;
    }

    // Method for displaying summary
    public static void displaySummary(String[] page1Data, String[] page2Data) {
        System.out.println("\nRegistration Summary:");
        System.out.println("Name: " + page1Data[0]);
        System.out.println("Age: " + page1Data[1]);
        System.out.println("Register Number: " + page1Data[2]);
        System.out.println("Email: " + page2Data[0]);
        System.out.println("Password: " + "*".repeat(page2Data[1].length())); // Mask password
    }
}