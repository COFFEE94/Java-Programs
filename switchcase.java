
import java.util.Scanner;

public class switchcase {
    public static void main(String[] args) {
       try (Scanner sc = new Scanner(System.in)) {
       System.out.println("enter day number: ");
       int day=sc.nextInt();

         switch (day) {
            case 1 -> System.out.println("MON");
            case 2 -> System.out.println("TUE");
            case 3 -> System.out.println("WED");
            case 4 -> System.out.println("THUR");
            case 5 -> System.out.println("FRI");
            case 6 -> System.out.println("SAT");
            case 7 -> System.out.println("SUN");
            default -> System.out.println("INVALID");
         }
         }
    }
      }
