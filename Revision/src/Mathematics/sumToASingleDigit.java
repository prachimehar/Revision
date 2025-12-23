package Mathematics;

public class sumToASingleDigit {
    public static int singleDigitSum(int n){
        if(n < 10) return n;
        int sum = 0;
        while(n != 0){
            sum += n % 10;
            n = n / 10;
        }
        return singleDigitSum(sum);
    }
    static void main() {
        int n = 987;
        System.out.println(singleDigitSum(n));
    }
}
