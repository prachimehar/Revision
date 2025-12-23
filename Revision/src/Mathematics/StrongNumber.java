package Mathematics;

public class StrongNumber {
    public static int fact(int n) {
        int facto = 1;
        for (int i = 1; i <= n; i++) {
            facto = facto * i;
        }
        return facto;
    }
    static void main() {

        int n = 145;
        int temp = n;   // store original number
        int sum = 0;

        while (n != 0) {
            int rem = n % 10;
            sum += fact(rem);
            n = n / 10;
        }

        if (sum == temp) {
            System.out.println("Strong number");
        } else {
            System.out.println("Not a strong number");
        }
    }
}
