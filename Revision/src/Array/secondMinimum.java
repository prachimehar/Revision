package Array;

public class secondMinimum {
    static void main() {
        int[] arr = {1,2,9,3,4,15,5,6};
        int min = Integer.MAX_VALUE;
        int secMin = Integer.MAX_VALUE;
        for(int i=0; i < arr.length; i++){
            if(arr[i] < min){
                secMin = min; min = arr[i];
            }
            else if(arr[i] < secMin && arr[i] != min){
                secMin = arr[i];
            }
        }
        System.out.print("maximum value:"+ min +"second maximum value : "+ secMin);
    }
}
