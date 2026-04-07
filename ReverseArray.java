//3)Program to Find Largest Number in Array
//reverse order
import java.util.Scanner;

public class ReverseArray {
    public static void main(String[] args) {

        Scanner sc= new Scanner(System.in);
        System.out.println("enter the number");
        int num=sc.nextInt();
        int temp=num;
        int sum=0;
        while(num>0){
            int digit=num%10;
            sum=sum+(digit*digit*digit);
        }

if(sum==temp){


    System.out.println("this is amstrong");}

    else
        {System.out.println("its not amstrong");}
    }
}
