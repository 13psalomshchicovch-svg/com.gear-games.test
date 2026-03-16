package zip;

import java.util.stream.IntStream;

public class CompressNumbers {

    public static int[] compressingNumbers(int[] arr) {
        if (arr == null || arr.length == 0) {
            return new int[0];
        }

        return IntStream.range(0, arr.length)
                .filter(i -> i == 0 || arr[i] != arr[i - 1])
                .map(i -> arr[i])
                .toArray();
    }

}
