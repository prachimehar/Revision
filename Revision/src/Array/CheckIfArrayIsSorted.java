package Array;

public class CheckIfArrayIsSorted {
    static void main() {
        int[] arr = {1,18,9,7,15,10,62,0};
        boolean isSort = true;
        for(int i = 0; i < arr.length - 1; i++){
            if(arr[i] > arr[i+1]){
                isSort = false;
                break;
            }
        }
        System.out.print(isSort);
    }
}
