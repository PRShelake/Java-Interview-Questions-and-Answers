
import java.util.Scanner;

class FibonacciSeries {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the number of terms:");
        int n = scanner.nextInt();

        scanner.close();

        if (n <= 0) {
            System.out.println("Please enter a positive number.");
            return;
        }

        int a = 0, b = 1;

        if (n == 1) {
            System.out.println(a);
            return;
        }

        System.out.print(a + " " + b + " ");

        for (int i = 2; i < n; i++) {

            int c = a + b;

            System.out.print(c + " ");

            a = b;
            b = c;
        }
    }
}

