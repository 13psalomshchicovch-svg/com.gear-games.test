package database;

import org.junit.jupiter.params.provider.Arguments;

import java.util.stream.Stream;

public class SteamData {

    public static Stream<Arguments> setArrayStreamOfDataBase() {

        return Stream.of(
                Arguments.of(new int[]{1, 1, 2, 2, 3}, new int[]{1, 2, 3}),
                Arguments.of(new int[]{0, 0, 1, 1, 0}, new int[]{0, 1, 0}),
                Arguments.of(new int[]{5, 5, 5, 4}, new int[]{5, 4}),
                Arguments.of(new int[]{1, 2, 3, 4, 5}, new int[]{1, 2, 3, 4, 5}),
                Arguments.of(new int[]{10, 10, 20, 10, 10}, new int[]{10, 20, 10}),
                Arguments.of(new int[]{1, 1, 1, 2, 2, 1, 1}, new int[]{1, 2, 1}),
                Arguments.of(new int[]{1, 1, 2, 2, 1, 1, 3, 3, 2, 2}, new int[]{1, 2, 1, 3, 2})
        );
    }
}
