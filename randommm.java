import java.util.Random;

public class randommm {
    public static void main(String[] args) {
        Boolean isHeads;
        Random random=new Random();
        
        isHeads =random.nextBoolean();

        if(isHeads){
        System.out.println("HEADS");}
        else{
        System.out.println("TAILS");
        }
    }
}
