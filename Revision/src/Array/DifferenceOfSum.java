package Array;

public class DifferenceOfSum {

    public static int diffOfSum(int n, int m) {
        int divisibleSum = 0;
        int nonDivisibleSum = 0;

        for (int i = 1; i <= m; i++) {
            if (i % n == 0) {
                divisibleSum += i;
            } else {
                nonDivisibleSum += i;
            }
        }
        return Math.abs(nonDivisibleSum - divisibleSum);
    }

    public static void main(String[] args) {
        int n = 4;
        int m = 20;

        int diff = diffOfSum(n, m);
        System.out.println(diff);
    }
}
