import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numberOfReesePeanutButterCups = scanner.nextInt();
        boolean isWeekend = scanner.nextBoolean();

        boolean isWeekParty = numberOfReesePeanutButterCups > 9 && numberOfReesePeanutButterCups < 21 && !isWeekend;
        boolean isWeekendParty = numberOfReesePeanutButterCups > 14 && numberOfReesePeanutButterCups < 26 && isWeekend;

        System.out.println(isWeekendParty || isWeekParty);
        scanner.close();
    }
}