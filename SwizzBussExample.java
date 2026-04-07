public class SwizzBussExample {
    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("swizzbuss");
            } else if (i % 3 == 0) {
                System.out.println("swizz");
            } else if (i % 5 == 0) {
                System.out.println("buss");
            } else {
                System.out.println(i);
            }
        }
    }
}