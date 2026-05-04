
import java.util.Scanner;

public class Swap {
    public static void main(String[] args) {
        int m,n;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter forst num:");
        m=sc.nextInt();
        System.out.println("Enter second number:");
        n=sc.nextInt();
        m=m^n;
        n=m^n;
        m=m^n;
        System.out.println("After swapping:");
        System.out.println("First number (m): " + m);
        System.out.println("Second number (n): " + n);
        sc.close();
    }
    
}
