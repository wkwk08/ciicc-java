/*
 * Task 8: Variable Arguments and Cumulative Sums
 */

public class Task8 {

    public static int sumAll(int... nums) {
        int totalSum = 0;

        for (int i = 0; i < nums.length; i++) {
            int n = nums[i];
            totalSum += n;

            int cumSum = 0;
            System.out.print(n + " = (");

            for (int j = 1; j <= n; j++) {
                cumSum += j;
                System.out.print(j);
                if (j < n) {
                    System.out.print("+");
                }
            }

            System.out.println(") = " + cumSum);
        }

        return totalSum;
    }

    public static void main(String[] args) {
        int total = sumAll(4, 5, 10);
        System.out.println("Sum of all parameters: " + total);
    }
}