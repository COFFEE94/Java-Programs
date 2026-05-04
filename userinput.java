
import java.util.Scanner;

public class userinput {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        System.out.print("Enter your height: ");
        float height = scanner.nextFloat();

        System.out.println("You are " + height + " feet tall and your name is, " + name + "!");

        scanner.close();
    }
}
