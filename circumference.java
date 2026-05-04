import java.util.Scanner;

public class circumference {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter 1 to find circumference, 2 to find area, 3 to find volume:");
        int n = scanner.nextInt();

        if (n == 1) {
            System.out.print("Enter the radius to find the circumference: ");
            double radius = scanner.nextDouble();
            double circumference = 2 * Math.PI * radius;
            System.out.println("The circumference is: " + circumference);
        } else if (n == 2) {
            System.out.print("Enter the radius to find the area: ");
            double radius = scanner.nextDouble();
            double area = Math.PI * Math.pow(radius, 2);
            System.out.println("The area is: " + area);
        } else if (n == 3) {
            System.out.print("Enter the radius to find the volume: ");
            double radius = scanner.nextDouble();
            double volume = (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
            System.out.println("The volume is: " + volume);
        } else {
            System.out.println("Invalid input. Please enter 1, 2, or 3.");
        }

        scanner.close();
    }

}
