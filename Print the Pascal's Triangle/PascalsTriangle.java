import java.util.Scanner;

public class PascalsTriangle {
    public static void main(String[] args) {
        // Step 1: Accept the number of rows for Pascal's Triangle
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows for Pascal's Triangle: ");
        int rows = sc.nextInt();

        // Step 2: Outer loop for each row
        for (int i = 0; i < rows; i++) {
            // Step 3: Print spaces for alignment
            for (int j = 0; j < rows - i; j++) {
                System.out.print(" ");
            }

            // Step 4: Print Pascal's Triangle values for each row
            int number = 1;  // The first number in each row is always 1
            for (int j = 0; j <= i; j++) {
                System.out.print(number + " ");
                number = number * (i - j) / (j + 1);  // Update the number using binomial coefficient formula
            }

            // Move to the next line after printing each row
            System.out.println();
        }

        // Closing the scanner object
        sc.close();
    }
}
