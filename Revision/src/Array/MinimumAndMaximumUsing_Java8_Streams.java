package Array;

import java.util.Arrays;
import java.util.Comparator;

public class MinimumAndMaximumUsing_Java8_Streams {
    static void main() {
        int[] arr = {1, 2, 9, 3, 4, 15, 5, 6};

// min
        int min = Arrays.stream(arr)
                .min()
                .orElseThrow();

// second min
        int secondMin = Arrays.stream(arr)
                .distinct()
                .sorted()
                .skip(1)
                .findFirst()
                .orElseThrow();

// max
        int max = Arrays.stream(arr)
                .max()
                .orElseThrow();

// second max
        int secondMax = Arrays.stream(arr)
                .distinct()
                .boxed()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElseThrow();

        System.out.println("Min = " + min);
        System.out.println("Second Min = " + secondMin);
        System.out.println("Max = " + max);
        System.out.println("Second Max = " + secondMax);

    }
}
