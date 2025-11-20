package coding;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.*;
class CommonIntegerTest {

    @Test
    public void testFetchCommonElement_WithCommonElements() {
        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {4, 5, 6, 7, 8};

        Set<Integer> expected = Set.of(4, 5);
        Set<Integer> actual = collectPrintedOutput(() -> CommonInteger.fetchCommonElement(arr1, arr2));

        assertEquals(expected, actual);
    }

    @Test
    public void testFetchCommonElement_NoCommonElements() {
        int[] arr1 = {1, 2, 3};
        int[] arr2 = {4, 5, 6};

        Set<Integer> expected = Set.of();
        Set<Integer> actual = collectPrintedOutput(() -> CommonInteger.fetchCommonElement(arr1, arr2));

        assertEquals(expected, actual);
    }

    @Test
    public void testFetchCommonElement_EmptyArrays() {
        int[] arr1 = {};
        int[] arr2 = {};

        Set<Integer> expected = Set.of();
        Set<Integer> actual = collectPrintedOutput(() -> CommonInteger.fetchCommonElement(arr1, arr2));

        assertEquals(expected, actual);
    }

    @Test
    public void testFetchCommonElement_WithDuplicates() {
        int[] arr1 = {1, 2, 2, 3, 4};
        int[] arr2 = {2, 2, 3, 5, 6};

        Set<Integer> expected = Set.of(2, 3);
        Set<Integer> actual = collectPrintedOutput(() -> CommonInteger.fetchCommonElement(arr1, arr2));

        assertEquals(expected, actual);
    }

    @Test
    public void testStreamFilterAndDistinct_WithDuplicates() {
        int[] arr1 = {1, 2, 2, 3, 4};
        int[] arr2 = {2, 2, 3, 5, 6};

        Set<Integer> expected = Set.of(2, 3);
        Set<Integer> actual = IntStream.of(arr1)
                .filter(x -> IntStream.of(arr2).anyMatch(y -> x == y))
                .boxed()
                .collect(Collectors.toSet());

        assertEquals(expected, actual);
    }

    @Test
    public void testLargeArrays_Performance() {
        int[] arr1 = IntStream.range(0, 10000).toArray();
        int[] arr2 = IntStream.range(5000, 15000).toArray();

        Set<Integer> expected = IntStream.range(5000, 10000).boxed().collect(Collectors.toSet());
        Set<Integer> actual = collectPrintedOutput(() -> CommonInteger.fetchCommonElement(arr1, arr2));

        assertEquals(expected, actual);
    }

    // Helper method to capture printed output and convert to a Set
    private Set<Integer> collectPrintedOutput(Runnable code) {
        java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(out));
        code.run();
        System.setOut(System.out);

        String[] output = out.toString().split("\\r?\\n");
        Set<Integer> result = new HashSet<>();
        for (String s : output) {
            if (!s.trim().isEmpty()) {
                result.add(Integer.parseInt(s.trim()));
            }
        }
        return result;
    }
}