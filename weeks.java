
import java.util.Scanner;

public class weeks {
    public static void main(String[] args) {
        int x;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a day:");
        x=sc.nextInt();


        if(x==1)
        {
            System.out.println("MONDAY");
        }
      else if(x==2){
                System.out.println("TUESDAY");
            }
      else if(x==3){
                System.out.println("WEDNESDAY");
            }
       else if(x==4){
                System.out.println("THURSDAY");
            }
       else if(x==5){
                System.out.println("FRIDAY");
            }
       else if(x==6){
                System.out.println("SATURDAY");
            }
       else if(x==7){
                System.out.println("SUNDAY");
            }
            else{
            System.out.println("NOT A NUMBER");
        }     
    }
    }

    
