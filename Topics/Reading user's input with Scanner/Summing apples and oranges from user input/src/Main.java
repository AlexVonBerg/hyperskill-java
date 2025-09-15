import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        int numberOfApples = scanner.nextInt();
        int numberOfOranges = scanner.nextInt();

        int result = numberOfApples + numberOfOranges;

        System.out.println(result);
    }
}