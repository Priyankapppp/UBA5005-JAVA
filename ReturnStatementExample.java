public class ReturnStatementExample {
    public static void main(String[] args) {
        System.out.println("Using return statement in a method:");

        int sum = addNumbers(5, 10);
        System.out.println("Sum: " + sum);
    }

    public static int addNumbers(int a, int b) {
        return a + b;
    }
} 