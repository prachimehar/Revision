package Array;

public class reverseArray {
    static void main() {
        int[] arr = {1, 2, 3, 4, 5};
        int start = 0;
        int end = arr.length - 1;

        while(start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        for(int x : arr) {
            System.out.print(x + " ");
        }

//        int[] arr = {1, 2, 3, 4, 5};
//        int n = arr.length - 1;
//
//        for(int i = n; i >= 0; i--) {
//            System.out.print(arr[i] + " ");
//        }
    }
}
