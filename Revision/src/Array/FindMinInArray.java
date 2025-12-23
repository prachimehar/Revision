package Array;

public class FindMinInArray {
    static void main() {
        int[] arr = {1,2,3,4,5};
        int min = Integer.MAX_VALUE;

        for(int i = 0; i < arr.length; i++){
            if(arr[i] < min){
                min = arr[i];
            }
        }

        System.out.print("minimum of array " + min);

    }
}
