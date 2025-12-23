package Array;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ReverseArrayUsingStreams {
    static void main() {
        // for int[]
        int[] arr = {1, 2, 3, 4, 5};

        int[] reversed = IntStream.range(0, arr.length)
                .map(i -> arr[arr.length - 1 - i])
                .toArray();
        System.out.println(Arrays.toString(reversed));

        // for Integer[]
        Integer[] arr1 = {1, 2, 3, 4, 5};

        List<Integer> rev = Arrays.stream(arr1)
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());

        System.out.println(rev);
    }
}
