import java.util.Scanner;

public class RegistrationForm {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Registration Form");
        System.out.println("==================");

        // Input name
        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        // Input age
        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        scanner.nextLine(); // consume newline

        // Input register number
        System.out.print("Enter register number: ");
        String registerNumber = scanner.nextLine();

        // Input email
        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        // Input password
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        // Validation using if-else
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

        if (isValid) {
            System.out.println("Successfully registered!");
        } else {
            System.out.println("Registration failed:");
            System.out.println(errorMessage);
        }

        scanner.close();
    }
    
}