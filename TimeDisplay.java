import java.util.Scanner;

public class TimeDisplay {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number (1-5): ");
        int n = sc.nextInt();

        switch(n) {

            case 1:
                System.out.println("Morning");
                break;

            case 2:
                System.out.println("Afternoon");
                break;

            case 3:
                System.out.println("Evening");
                break;

            case 4:
                System.out.println("Night");
                break;

            case 5:
                System.out.println("Midnight");
                break;

            default:
                System.out.println("Invalid Time");
        }

        sc.close();
    }
}
