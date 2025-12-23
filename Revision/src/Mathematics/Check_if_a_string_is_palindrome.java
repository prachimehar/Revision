package Mathematics;

public class Check_if_a_string_is_palindrome {
    static void main() {
        int n = 1234;
        int temp = n;
        int rev = 0;

        while (n > 0) {
            int rem = n % 10;
            rev = rev * 10 + rem;
            n = n / 10;
        }

        if (rev == temp) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}
