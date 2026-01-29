import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Escribe un número del 1 al 100: ");
        int number = scanner.nextInt();

        System.out.println(RandomNumberCompare.getCompare(number));
    }
}