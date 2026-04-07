public class TryCatchExample {
    public static void main(String[] args) {
        System.out.println("Using try-catch statement:");

        try {
            int result = 10 / 0;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero");
        }

        System.out.println("Program continues after exception");
    }
}