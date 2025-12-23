package Mathematics;

public class CountDigits {
    static void main() {
        int n = 1234;
        int c = 0;

        while(n != 0) {
            c++;
            n = n / 10;
        }

        System.out.println("count of digits is " + c);

    }
}
