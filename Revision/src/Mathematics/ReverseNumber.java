package Mathematics;

public class ReverseNumber {
    static void main() {
        int num = 1234;
        int rev = 0;

        while(num > 0) {
            int lastDigit = num % 10;   // get last digit
            rev = rev * 10 + lastDigit; // build reverse number
            num = num / 10;             // remove last digit
        }

        System.out.println("Reversed = " + rev);
    }
}
