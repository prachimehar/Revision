package Array;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class CountFrequencyUsingStreams {
    static void main() {
        int[] arr = {1, 2, 2, 3, 3, 3};

        Map<Integer, Long> freq = Arrays.stream(arr)
                .boxed()
                .collect(Collectors.groupingBy(e -> e, Collectors.counting()));

        System.out.println(freq);

    }
}
