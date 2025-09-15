import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int input = scanner.nextInt();

        int tensDigit = (input / 10) % 10;

        System.out.println(tensDigit);

        scanner.close();
    }
}