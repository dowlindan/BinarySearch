package edu.drexel.se320;

// Core JUnit 5
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.NoSuchElementException;

import org.junit.jupiter.api.Test;

public class OpenBoxTests extends BinarySearchBase {

    public <T extends Comparable<T>> void assertUnsortedArray(T[] arr, T elem) {
        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            find(arr, elem);
        });
        assertEquals(e.getMessage(), "Array was discovered to be unsorted.");
    }

    public <T extends Comparable<T>> void assertNullItemDiscovered(T[] arr, T elem) {
        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            find(arr, elem);
        });
        assertEquals(e.getMessage(), "Array was discovered to have a null member.");
    }

    @Test
    public void nullArrayRaisesExceptionWithMessage() {
        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            find(null, 0);
        });
        // Since we can look inside the function, we can see what the error message
        // should be as well.
        assertEquals(e.getMessage(), "Array cannot be null.");
    }

    @Test
    public void emptyArrayRaisesExceptionWithMessage() {
        Integer[] arr = {};

        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            find(arr, 0);
        });
        assertEquals(e.getMessage(), "Array cannot be empty.");
    }

    @Test
    public void nullSearchElementRaisesExceptionWithMessage() {
        Integer[] arr = { 0 };

        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            find(arr, null);
        });
        assertEquals(e.getMessage(), "Search element cannot be null.");
    }

    @Test
    public void oneIterationElemInMiddle() {
        Integer[] arr = { 0 };
        Integer elem = 0;

        assertEquals(0, find(arr, elem));
    }

    @Test
    public void twoIterationsMidLessThanElem() {
        Integer[] arr = { 0, 1 };
        Integer elem = 1;

        assertEquals(1, find(arr, elem));
    }

    @Test
    public void twoIterationsMidGreaterThanElem() {
        Integer[] arr = { 0, 1, 2 };
        Integer elem = 0;

        assertEquals(0, find(arr, elem));
    }

    @Test
    public void noMatchRaisesExceptionWithMessage() {
        Integer[] arr = { 0, 1, 2 };
        Integer elem = 3;

        Exception e = assertThrows(NoSuchElementException.class, () -> {
            find(arr, elem);
        });
        assertEquals(e.getMessage(), "Search element was not found.");
    }

    @Test
    public void detectedLowHigherThanMidRaisesExceptionWithMessage() {
        Integer[] arr = { 999, 1, 2, 3, 4 };
        Integer elem = 1;

        assertUnsortedArray(arr, elem);
    }

    @Test
    public void detectedLowHigherThanHighRaisesExceptionWithMessage() {
        Integer[] arr = { 5, 1, 6, 3, 4 };
        Integer elem = 1;

        assertUnsortedArray(arr, elem);
    }

    @Test
    public void detectedMidHigherThanHighRaisesExceptionWithMessage() {
        Integer[] arr = { 0, 1, 5, 3, 4 };
        Integer elem = 1;

        assertUnsortedArray(arr, elem);
    }

    @Test
    public void arrayWithNullLowItem() {
        Integer[] arr = { null, 1, 2 };
        Integer elem = 0;

        assertNullItemDiscovered(arr, elem);
    }

    @Test
    public void arrayWithNullMidItem() {
        Integer[] arr = { 0, null, 2 };
        Integer elem = 0;

        assertNullItemDiscovered(arr, elem);
    }

    @Test
    public void arrayWithNullHighItem() {
        Integer[] arr = { 0, 1, null };
        Integer elem = 0;

        assertNullItemDiscovered(arr, elem);
    }
}