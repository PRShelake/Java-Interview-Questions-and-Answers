import java.util.Scanner;

public class DigitCounter {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Prompt the user for input
        System.out.print("Enter an integer: ");
        int number = sc.nextInt();

        // Step 2: Initialize a counter variable
        int count = 0;
        int tempNumber = number;

        // Step 3: Count the digits using a loop
        while (tempNumber != 0) {
            tempNumber /= 10;  // Remove the last digit
            count++;  // Increment the count
        }

        // Special case for 0
        if (number == 0) {
            count = 1;
        }

        // Step 4: Display the result
        System.out.println("The number of digits in " + number + " is " + count);
        sc.close();
    }
}
