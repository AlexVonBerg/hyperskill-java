import java.util.Scanner;

public class Main {

    public static void main(String args[]) {
        // Create a Scanner object to read input
        Scanner in = new Scanner(System.in);

        // Read the next integer
        int n = in.nextInt(); 

        System.out.println(n * n);

        System.out.println(n * n * n);

        System.out.println(n * n * n * n);

        in.close();
    }
}