import java.util.Random;

public class RandomNumberCompare {

    public static int getRandom(){
        Random randomNumber = new Random();
        return randomNumber.nextInt(101) + 1;
    }

    public static String getCompare(int number){
        int randomNumber = getRandom();

        if (randomNumber < number) return number+" mayor al random " + randomNumber;
        if (randomNumber > number) return number+" Es menor al random " + randomNumber;

        return number+" Es igual al random " + randomNumber;
    }
}
