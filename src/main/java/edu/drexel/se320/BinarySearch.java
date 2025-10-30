package edu.drexel.se320;

import java.util.NoSuchElementException;

public class BinarySearch {

    // DO NOT MODIFY THIS SIGNATURE
    // This includes the protected modifier; the autograder currently relies
    // on a combination of overloading and visibility hacks to swap out your
    // code at runtime to test your test suite.
    /**
     * Performs a binary search on an array of comparable objects. Checks array,
     * search element, and array
     * items it discovers throughout the searching process. Keeps it simple by
     * throwing an IllegalArgumentException every time something null is discovered,
     * as to not assume how to handle null cases with each object.
     * 
     * @param array  Array of non-null objects
     * @param elem   Non-null search element
     * @param throws NoSuchElementException if no match, IllegalArgumentException if
     *               invalid or null argument
     * @return index of match
     */
    protected static <T extends Comparable<T>> int binarySearchImplementation(T[] array, T elem) {
        if (array == null) {
            throw new IllegalArgumentException("Array cannot be null.");
        }
        if (array.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty.");
        }
        if (elem == null) {
            throw new IllegalArgumentException("Search element cannot be null.");
        }
        int low = 0;
        int high = array.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            T lowVal = array[low];
            T highVal = array[high];
            T candidate = array[mid];
            if (candidate == null || lowVal == null || highVal == null) {
                throw new IllegalArgumentException("Array was discovered to have a null member.");
            }
            if (lowVal.compareTo(candidate) > 0 || lowVal.compareTo(highVal) > 0
                    || candidate.compareTo(highVal) > 0) {
                throw new IllegalArgumentException("Array was discovered to be unsorted.");
            }
            if (elem.equals(candidate)) {
                return mid;
            }
            if (elem.compareTo(candidate) > 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        throw new NoSuchElementException("Search element was not found.");
    }
}