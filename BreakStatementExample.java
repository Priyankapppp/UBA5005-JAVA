public class BreakStatementExample {
    public static void main(String[] args) {
        System.out.println("Using break statement in a FOR loop:");

        for (int i = 1; i <= 10; i++) {
            if (i == 6) {
                break;
            }
            System.out.println(i);
        }

        System.out.println("Loop broken at i=6");
    }
}