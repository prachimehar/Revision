package Mathematics;

public class Pallindrome {
    static void main() {
        int n = 121;
        int temp = n;
        int rev = 0;
        boolean isPallin = false;
        while(n > 0){
            int rem = n % 10;
            rev = rev*10+rem;
            n = n/10;
        }

        if(temp == rev){
            System.out.println("pallindrome");
        }
        else{
            System.out.println("not pallindrome");
        }
    }
}
