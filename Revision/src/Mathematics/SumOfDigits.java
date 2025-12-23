package Mathematics;

public class SumOfDigits {
    static void main() {
        int N = 10;
        int sum = 0;

        for (int i = 1; i <= N; i++) {
            sum += i;
        }

        System.out.println("Sum of first " + N + " numbers: " + sum);

    }
}
