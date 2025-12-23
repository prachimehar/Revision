package Array;

import java.util.Arrays;

public class RemoveDuplicatesUsingStreams {
    static void main() {
        int[] arr = {1,2,2,3,4,5};

        // for int[]
        int[] unique = Arrays.stream(arr)
                .distinct()
                .toArray();

        // For Integer[]:
        Integer[] arr1 = {1, 2, 3, 4, 5};
        Integer[] unique1 = Arrays.stream(arr1)
                .distinct()
                .toArray(Integer[]::new);
    }
}
