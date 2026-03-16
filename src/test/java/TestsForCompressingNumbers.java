import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;


import static zip.CompressNumbers.compressingNumbers;
import static org.junit.jupiter.api.Assertions.*;


public class TestsForCompressingNumbers {

    // Обычно, я бы их спрятал в DataBase как отдельный класс или файл, по этому они будут public

    @MethodSource("database.SteamData#setArrayStreamOfDataBase")
    @ParameterizedTest(name = "[{index}] {0} сжатие в {1}")
    @DisplayName("Валидные значения массива с различным размером")
    void positiveTestsCompressingNumbers(
            int[] input,
            int[] expected) {

        assertArrayEquals(expected, compressingNumbers(input));
    }

    @Test
    @DisplayName("Пустой массив должен вернуть пустой массив")
    void shouldReturnEmptyArrayForEmptyInput() {
        int[] input = new int[0];
        int[] result = compressingNumbers(input);

        assertNotNull(result);
        assertArrayEquals(new int[0], result);
        assertEquals(0, result.length);
    }

    @ParameterizedTest
    @NullSource
    @DisplayName("null должен вернуть пустой массив")
    void shouldReturnEmptyArrayForNullInput(int[] input) {

        int[] result = compressingNumbers(input);
        assertNotNull(result);
        assertArrayEquals(new int[0], result);

    }

    @Test
    @DisplayName("Массив из одного элемента")
    void shouldReturnSameArrayWithSingleElement() {

        int[] input = {42};
        assertArrayEquals(input, compressingNumbers(input));

    }

    @Test
    @DisplayName("Все элементы одинаковые, должен остаться один элемент")
    void shouldLeaveSingleElementWhenAllAreEqual() {

        int[] input = {8, 8, 8, 8, 8, 8};
        assertArrayEquals(new int[]{8}, compressingNumbers(input));

    }

    @Test
    @DisplayName("Отрицательные числа и нули")
    void shouldHandleNegativeNumbersAndZeroCorrectly() {

        int[] input = {-5, -5, 0, 0, -5, 3, 3};
        int[] expected = {-5, 0, -5, 3};
        assertArrayEquals(expected, compressingNumbers(input));

    }
}

