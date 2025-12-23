package Array;

public class Sorting {
    static void main() {
        int[] arr = {1,18,9,7,15,10,62,0};
        for(int i = 0; i< arr.length; i++){
            for(int j = i+1; j < arr.length; j++){
                if(arr[i] > arr[j]){
                    int t = arr[i];
                    arr[i] = arr[j];
                    arr[j] = t;
                }

            }
        }
        for(int num: arr){
            System.out.print(num +" ");
        }
    }
}
