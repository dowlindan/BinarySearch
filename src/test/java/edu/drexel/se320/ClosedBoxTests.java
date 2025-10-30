package edu.drexel.se320;

// Core JUnit 5
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.Test;

public class ClosedBoxTests extends BinarySearchBase {

    // Specifications to test:
    // 1. Operation should not modify the array
    // 2. Search operations should either a) return an index or b) throw an
    // exception.
    // 3. If your search operation returns a number that is valid, the item at the
    // element at index should be .equals the sought after element
    //

    // Verifies specifications 1, 2a, and 3.
    public <T extends Comparable<T>> void assertSuccessfulFind(T[] array, T elem) {
        T[] arrayCopy = array.clone();

        int index = find(array, elem);

        assertTrue(Arrays.equals(array, arrayCopy));
        assertEquals(array[index], elem);
    }

    // Verifies specifications 1 and 2b. 3 is N/A.
    public <T extends Comparable<T>> void assertNoSuchElement(T[] array, T elem) {
        T[] arrayCopy = array.clone();

        assertThrows(NoSuchElementException.class, () -> {
            find(array, elem);
        });
        assertTrue(Arrays.equals(array, arrayCopy));
    }

    // Verifies specification 1 and 2b. 3 is N/A.
    public <T extends Comparable<T>> void assertIllegalArgument(T[] array, T elem) {
        T[] arrayCopy = array.clone();

        assertThrows(IllegalArgumentException.class, () -> {
            find(array, elem);
        });
        assertTrue(Arrays.equals(array, arrayCopy));
        // In my opinion, for closed box testing this is all we can test for this case.
        // The specification only explains what type of error should be thrown, not the
        // message.
    }

    // Special case with null array:
    // Verifies specification 1 (the array remains null), and 2b. 3 is N/A.
    public <T extends Comparable<T>> void assertNullArrayIllegalArgument(T[] array, T elem) {
        assertThrows(IllegalArgumentException.class, () -> {
            find(array, elem);
        });
        assertNull(array);
    }

    // Test Names Follow this convention:
    // [null | empty | singleton | sortedEvenLength | sortedOddLength |
    // unsortedEvenLength | unsortedOddLength ]Array[With | Without][Null |
    // NonNull]SearchElem[AtBeginning | InMiddle | AtEnd | Twice]

    // Null arrays
    @Test
    public void nullArrayWithoutNullSearchElement() {
        Integer[] arr = null;
        Integer elem = null;

        assertNullArrayIllegalArgument(arr, elem);
    }

    @Test
    public void nullArrayWithoutNonNullSearchElem() {
        Integer[] arr = null;
        Integer elem = 0;
        assertNullArrayIllegalArgument(arr, elem);
    }

    // Empty arrays
    @Test
    public void emptyArrayWithoutNullSearchElem() {
        Integer[] arr = {};
        Integer elem = null;
        assertIllegalArgument(arr, elem);
    }

    @Test
    public void emptyArrayWithoutNonNullSearchElem() {
        Integer[] arr = {};
        Integer elem = 0;
        assertIllegalArgument(arr, elem);
    }

    // Singleton arrays
    @Test
    public void singletonArrayWithoutNullSearchElem() {
        Integer[] arr = { 0 };
        Integer elem = null;
        assertIllegalArgument(arr, elem);
    }

    @Test
    public void singletonArrayWithoutNonNullSearchElem() {
        Integer[] arr = { 0 };
        Integer elem = 1;
        assertNoSuchElement(arr, elem);
    }

    @Test
    public void singletonArrayWithNonNullSearchElem() {
        Integer[] arr = { 0 };
        Integer elem = 0;
        assertSuccessfulFind(arr, elem);
    }

    // Sorted even-length arrays
    @Test
    public void sortedEvenLengthArrayWithoutNullSearchElement() {
        Integer[] arr = { 0, 1, 2, 3, 4, 5, 6, 7, 8, 9 };
        Integer elem = null;
        assertIllegalArgument(arr, elem);
    }

    @Test
    public void sortedEvenLengthArrayWithoutNonNullSearchElement() {
        Integer[] arr = { 0, 1, 2, 3, 4, 5, 6, 7, 8, 9 };
        Integer elem = 10;
        assertNoSuchElement(arr, elem);
    }

    @Test
    public void sortedEvenLengthArrayWithNonNullElemAtBeginning() {
        Integer[] arr = { 0, 1, 2, 3, 4, 5, 6, 7, 8, 9 };
        Integer elem = 0;
        assertSuccessfulFind(arr, elem);
    }

    @Test
    public void sortedEvenLengthArrayWithNonNullElemInMiddle() {
        Integer[] arr = { 0, 1, 2, 3, 4, 5, 6, 7, 8, 9 };
        Integer elem = 4;
        assertSuccessfulFind(arr, elem);
    }

    @Test
    public void sortedEvenLengthArrayWithNonNullElemAtEnd() {
        Integer[] arr = { 0, 1, 2, 3, 4, 5, 6, 7, 8, 9 };
        Integer elem = 9;
        assertSuccessfulFind(arr, elem);
    }

    @Test
    public void sortedEvenLengthArrayWithNonNullElemTwice() {
        Integer[] arr = { 0, 1, 2, 3, 4, 5, 6, 7, 2, 9 };
        Integer elem = 2;
        assertSuccessfulFind(arr, elem);
    }

    // Sorted odd-length arrays
    @Test
    public void sortedOddLengthArrayWithoutNullSearchElement() {
        Integer[] arr = { 0, 1, 2, 3, 4, 5, 6, 7, 8, 9 };
        Integer elem = null;
        assertIllegalArgument(arr, elem);
    }

    @Test
    public void sortedOddLengthArrayWithoutNonNullSearchElement() {
        Integer[] arr = { 0, 1, 2, 3, 4, 5, 6, 7, 8, 9 };
        Integer elem = 10;
        assertNoSuchElement(arr, elem);
    }

    @Test
    public void sortedOddLengthArrayWithNonNullElemAtBeginning() {
        Integer[] arr = { 0, 1, 2, 3, 4, 5, 6, 7, 8 };
        Integer elem = 0;
        assertSuccessfulFind(arr, elem);
    }

    @Test
    public void sortedOddLengthArrayWithNonNullElemInMiddle() {
        Integer[] arr = { 0, 1, 2, 3, 4, 5, 6, 7, 8 };
        Integer elem = 4;
        assertSuccessfulFind(arr, elem);
    }

    @Test
    public void sortedOddLengthArrayWithNonNullElemAtEnd() {
        Integer[] arr = { 0, 1, 2, 3, 4, 5, 6, 7, 8 };
        Integer elem = 8;
        assertSuccessfulFind(arr, elem);
    }

    @Test
    public void sortedOddLengthArrayWithNonNullElemTwice() {
        Integer[] arr = { 0, 1, 2, 3, 4, 5, 6, 2, 8 };
        Integer elem = 2;
        assertSuccessfulFind(arr, elem);
    }
}