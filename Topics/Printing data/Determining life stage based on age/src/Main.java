import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // Create a Scanner object to read input
        Scanner sc = new Scanner(System.in);

        // Read the integer
        int age = sc.nextInt();

        String message = (age <= 12) ? "Child" :
                        (age <= 17) ? "Teenager" :
                        (age <= 59) ? "Adult":"Senior Citizen";
        System.out.println(message);

        sc.close();        
    }
}