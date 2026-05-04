import java.util.Scanner;

public class rectangle {
    public static void main(String[] args) {
        

        Double l=0d;
        Double w=0d;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the length of the rectangle: ");
        l=scanner.nextDouble();
        System.out.print("Enter the width of the rectangle: ");
        w=scanner.nextDouble();
         Double area=l*w;
            System.out.println("The area of the rectangle is: " + area + "CM²");

            scanner.close();
    }
}
