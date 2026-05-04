import java.util.Scanner;


public class discount {
    public static void main(String[] args) {

        Scanner scanner=new Scanner(System.in);

        int age;

        System.out.println("Enter your age: ");
        age=scanner.nextInt();

        if(age<18){
            System.out.println("You get a 10% DISCOUNT!!");
        }
        else if(age>=18){
            System.out.println("You get a 50% DISCOUNT!!");
        }
        else{
            System.out.println("Invalid input. Please enter a valid age.");
        }
        
    }
}
