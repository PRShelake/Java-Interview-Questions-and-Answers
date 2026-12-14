public class PerfectNumberExample {

    public static void main(String[] args) {

        int number = 28;

        if (isPerfectNumber(number)) {
            System.out.println(number + " is a perfect number.");
        } else {
            System.out.println(number + " is not a perfect number.");
        }
    }

    public static boolean isPerfectNumber(int number) {

        // Perfect numbers must be greater than 1.
        if (number <= 1) {
            return false;
        }

        long sum = 0;

        // Check all possible proper divisors.
        for (int divisor = 1; divisor <= number / 2; divisor++) {

            // A proper divisor leaves no remainder.
            if (number % divisor == 0) {
                sum += divisor;
            }
        }

        // A number is perfect when its proper divisors
        // add up to the original number.
        return sum == number;
    }
}
