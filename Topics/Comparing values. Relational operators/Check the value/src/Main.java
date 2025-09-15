import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double input = scanner.nextDouble();
        boolean lessThan10 = input < 10;
        System.out.println(lessThan10);
        scanner.close();
    }
}