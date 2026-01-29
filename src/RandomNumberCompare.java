import java.util.Random;

public class RandomNumberCompare {

    public static int getCompare(){
        Random randomNumber = new Random();
        return randomNumber.nextInt(101) + 1;
    }
}
