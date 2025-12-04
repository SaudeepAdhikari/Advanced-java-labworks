package Unit_1.Graphics;
import java.util.Scanner;

public class Fibonacci {
    public static void fibo() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of terms: ");
        int n = sc.nextInt();

        int first = 0, second = 1;

        System.out.print("Fibonacci Series: ");

        for (int i = 1; i <= n; i++) {
            System.out.print(first + " ");
            // Update values
            int next = first + second;
            first = second;
            second = next;
        }

        sc.close();
    }
}
