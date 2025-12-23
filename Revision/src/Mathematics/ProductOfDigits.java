package Mathematics;

public class ProductOfDigits {
    static void main() {
        int n = 1234;
        int product = 1;

        while(n != 0) {
            int rem = n % 10;
            product = product * rem;
            n = n / 10;
        }

        System.out.println("Product of digits is " + product);

    }
}
