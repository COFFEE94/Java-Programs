import java.util.Scanner;

public class weight{
    public static void main(String[] args) {
        
        System.out.println("WELCOME TO WEIGHT CONVERTER");

        double weightt, kg,lbs;
        int choice;

        Scanner scanner=new Scanner(System.in);
    
        System.out.println("Enter 1 to convert LBS-KG and 2 to convert KG-LBS: ");
        choice=scanner.nextInt();

        if(choice==1){
            System.out.println("Enter weight in LBS: ");
            weightt=scanner.nextDouble();
            kg=weightt*0.45359237;
            System.out.printf("Weight in KG:%.2f ",kg);
        }

        else if(choice==2){
            System.out.println("Enter weight in KG: ");
            weightt=scanner.nextDouble();
            lbs=weightt*2.20462262185;
            System.out.printf("Weight in LBS:%.2f ",lbs);
        }
        else{
            System.out.println("Invalid choice");
        }

        scanner.close();
        }
}