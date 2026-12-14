
import java.util.*;

public class GCD {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the First Number:");
        int num1 = sc.nextInt();

        System.out.println("Enter the Second Number:");
        int num2 = sc.nextInt();

        int min = num1 < num2 ? num1 : num2;
        int i;

        for (i = min; i >= 1; i--) {

            if ((num1 % i == 0) && (num2 % i == 0)) {
                break;
            }
        }

        System.out.println("GCD of " + num1 + " and " + num2 + " is " + i);

        sc.close();
    }
}

