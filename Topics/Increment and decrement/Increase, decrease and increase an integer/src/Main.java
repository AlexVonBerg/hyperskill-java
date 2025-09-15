import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);

        // read the integer from the input
        int inputInteger = inputScanner.nextInt();

        // increase by 1 -> 51
        inputInteger++;

        // decrease by 2 -> 49
        inputInteger--;
        inputInteger--;

        // increase by 3 -> 52
        inputInteger++;
        inputInteger++;
        inputInteger++;

        // print the final computed integer
        System.out.println(inputInteger);
        inputScanner.close();
    }
}