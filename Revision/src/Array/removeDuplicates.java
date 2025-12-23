package Array;

import java.util.HashSet;

public class removeDuplicates {
    static void main() {
        int[] arr = {1,2,2,3,5,6,6,7,8,8,9};
        int[] temp = new int[arr.length];
        int size = 0; // how many unique numbers we store

        for(int i = 0; i < arr.length; i++){
            boolean found = false;

            // check if arr[i] already exists in temp
            for(int j = 0; j < size; j++){
                if(arr[i] == temp[j]){
                    found = true;
                    break;
                }
            }

            // if not found, add to temp
            if(!found){
                temp[size] = arr[i];
                size++;
            }
        }
        // print only first 'size' numbers (unique ones)
        for(int i = 0; i < size; i++){
            System.out.print(temp[i] + " ");
        }

        System.out.println();
        // if order does not matters then hashset is good option :->
        int[] arr1 = {1,2,2,3,5,6,6,7,8,8,9};
        HashSet<Integer> set = new HashSet<>();

        for(int n : arr1){
            set.add(n);
        }

        System.out.print(set);
        System.out.println();

 // Remove duplicates WITHOUT extra array
        int length = arr.length;

        for (int i = 0; i < length; i++) {
            for (int j = i + 1; j < length; j++) {

                // check duplicate
                if (arr[i] == arr[j]) {

                    // shift left
                    for (int k = j; k < length - 1; k++) {
                        arr[k] = arr[k + 1];
                    }

                    length--;
                    j--;
                }
            }
        }
        for(int i = 0; i < length; i++){
            System.out.print(arr[i] + " ");
        }

    // Remove duplicates values from sorted array
        int[] arr2 = {1,2,2,3,3,4,5,5,6};
        int n = arr2.length;

        int res = 1; // next unique element index

        for(int i = 1; i < n; i++){
            if(arr2[i] != arr2[i-1]){
                arr2[res] = arr2[i];
                res++;
            }
        }

// print unique elements
        for(int i = 0; i < res; i++){
            System.out.print(arr2[i] + " ");
        }




    }
}
