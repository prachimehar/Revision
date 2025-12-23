package Array;

import java.util.Scanner;

public class findCount {
    public static int count(int[] arr, int num, int diff){
        int c = 0;
        for (int j : arr) {
            if (Math.abs(j - num) < diff) {
                c++;
            }
        }
        return c>0? c:-1;
    }
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }

        int num = sc.nextInt();
        int diff = sc.nextInt();

        int c = count(arr,num,diff);
        System.out.println(c);

    }
}
