package Mathematics;

public class ArmstrongNumber {
    static void main() {
        int n = 153;
        int temp = n;
        int armstrong = 0;

        while(n != 0) {
            int rem = n % 10;
            armstrong += rem * rem * rem;
            n = n / 10;
        }

        if (armstrong == temp) {
            System.out.println("Armstrong number");
        } else {
            System.out.println("Not an Armstrong number");
        }
    }
}
