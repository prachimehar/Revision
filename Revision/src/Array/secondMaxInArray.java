package Array;

public class secondMaxInArray {
    static void main() {
        int[] arr = {1,2,3,4,5};
        int max = Integer.MIN_VALUE;
        int secMax = Integer.MIN_VALUE;

        for(int i = 0; i < arr.length; i++){
            if(arr[i] > max){
                secMax = max;   // old max becomes second max
                max = arr[i];
            }
            else if(arr[i] > secMax && arr[i] != max){
                secMax = arr[i];
            }
        }

        System.out.println("Second Max: " + secMax);
    }
}
