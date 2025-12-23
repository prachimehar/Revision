package Array;

import java.util.Arrays;
import java.util.Comparator;

public class SortArrayUsingStreams {
    static void main() {
        // Ascending
        int[] arr = {1,2,3,4};
        int[] sorted = Arrays.stream(arr)
                .sorted()
                .toArray();

        // Descending
        Integer[] sortedDesc = Arrays.stream(arr)
                .boxed()
                .sorted(Comparator.reverseOrder())
                .toArray(Integer[]::new);

    }
}
