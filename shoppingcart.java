import java.util.Scanner;

public class shoppingcart {
    public static void main(String[] args) {
        int z;
        
    Scanner scanner=new Scanner(System.in);

    System.out.println("Enter the name of the item you buying:");
    String item=scanner.nextLine();

    System.out.println("Enter the price of  each item: ");
    Double price=scanner.nextDouble();

    System.out.println("How many eould you like to buy?: ");
    Integer quantity=scanner.nextInt();

    Double total=price*quantity;
    System.out.println("The total price of " + quantity + " " + item + " is: " + total);
    scanner.close();

    }
}
