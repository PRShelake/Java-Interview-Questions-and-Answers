public class FindMissingNumber{
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int n = 10;
        int totalSum = n * (n+1)/2;
        int arraySum = 0;
        for (int num: arr) {
            arraySum += num;
        }
        int missingNumber = totalSum - arraySum;
        System.out.println("The missing number is: "+ missingNumber);
    }
}

