package com.SuryaDharmasaputraSoerosoJBusIO;
import java.util.*;

/**
 * The Algorithm class provides methods for collecting elements from Iterable collections and arrays based on specified values or predicates.
 *
 * @param <T> The type of elements in the collections or arrays.
 */
public class Algorithm {

    /**
     * Private constructor to prevent instantiation of the class as it contains only static methods.
     */
    private Algorithm() {
    }

    /**
     * Collects elements from the provided iterable based on a specified value.
     *
     * @param <T>      The type of elements in the collection.
     * @param iterable The iterable collection.
     * @param value    The value to collect.
     * @return A list containing elements that match the given value.
     */
    public static <T> List<T> collect(Iterable<T> iterable, T value) {
        Iterator<T> i = iterable.iterator();
        return collect(i, value);
    }

    /**
     * Collects elements from the provided iterable based on a specified predicate.
     *
     * @param <T>       The type of elements in the collection.
     * @param iterable  The iterable collection.
     * @param predicate The predicate to filter elements.
     * @return A list containing elements that match the given predicate.
     */
    public static <T> List<T> collect(Iterable<T> iterable, Predicate<T> predicate) {
        Iterator<T> i = iterable.iterator();
        return collect(i, predicate);
    }

    /**
     * Collects elements from the provided array based on a specified value.
     *
     * @param <T>   The type of elements in the array.
     * @param array The array of elements.
     * @param value The value to collect.
     * @return A list containing elements that match the given value.
     */
    public static <T> List<T> collect(T[] array, T value) {
        Iterator<T> i = Arrays.stream(array).iterator();
        return collect(i, value);
    }

    /**
     * Collects elements from the provided iterator based on a specified value.
     *
     * @param <T>      The type of elements in the iterator.
     * @param iterator The iterator over elements.
     * @param value    The value to collect.
     * @return A list containing elements that match the given value.
     * @throws NullPointerException if the value is null
     */
    public static <T> List<T> collect(Iterator<T> iterator, T value) {
        Objects.requireNonNull(value);
        Predicate<T> predicate = value::equals;
        return collect(iterator, predicate);
    }

    /**
     * Collects elements from the provided array based on a specified predicate.
     *
     * @param <T>       The type of elements in the array.
     * @param array     The array of elements.
     * @param predicate The predicate to filter elements.
     * @return A list containing elements that match the given predicate.
     */
    public static <T> List<T> collect(T[] array, Predicate<T> predicate) {
        Iterator<T> i = Arrays.stream(array).iterator();
        return collect(i, predicate);
    }

    /**
     * Collects elements from the provided iterator based on a specified predicate.
     *
     * @param <T>      The type of elements in the iterator.
     * @param iterator The iterator over elements.
     * @param pred     The predicate to filter elements.
     * @return A list containing elements that match the given predicate.
     */
    public static <T> List<T> collect(Iterator<T> iterator, Predicate<T> pred) {
        List<T> list = new ArrayList<>();

        while (iterator.hasNext()) {
            T tempVar = iterator.next();
            if (pred.predicate(tempVar)) {
                list.add(tempVar);
            }
        }

        return list;
    }

    /**
     * Counts occurrences of an element in the iterator based on a specified value.
     *
     * @param <T>      The type of elements in the iterator.
     * @param iterator The iterator over elements.
     * @param value    The value to count occurrences.
     * @return The count of occurrences of the given value.
     * @throws NullPointerException if the value is null
     */
    public static <T> int count(Iterator<T> iterator, T value) {
        Objects.requireNonNull(value);
        Predicate<T> pred = value::equals;
        return count(iterator, pred);
    }

    /**
     * Counts occurrences of an element in the iterable based on a specified value.
     *
     * @param <T>      The type of elements in the iterable.
     * @param iterable The iterable collection.
     * @param value    The value to count occurrences.
     * @return The count of occurrences of the given value.
     * @throws NullPointerException if the value is null
     */
    public static <T> int count(Iterable<T> iterable, T value) {
        Objects.requireNonNull(value);
        Predicate<T> pred = value::equals;
        return count(iterable, pred);
    }

    /**
     * Counts occurrences of elements in the array based on a specified predicate.
     *
     * @param <T>   The type of elements in the array.
     * @param array The array of elements.
     * @param pred  The predicate to filter elements for counting.
     * @return The count of elements that match the given predicate.
     */
    public static <T> int count(T[] array, Predicate<T> pred) {
        Iterator<T> it = Arrays.stream(array).iterator();
        return count(it, pred);
    }

    /**
     * Counts occurrences of an element in the array based on a specified value.
     *
     * @param <T>   The type of elements in the array.
     * @param array The array of elements.
     * @param value The value to count occurrences.
     * @return The count of occurrences of the given value.
     * @throws NullPointerException if the value is null
     */
    public static <T> int count(T[] array, T value) {
        Iterator<T> it = Arrays.stream(array).iterator();
        Objects.requireNonNull(value);
        Predicate<T> pred = value::equals;
        return count(it, pred);
    }

    /**
     * Counts occurrences of elements in the iterable based on a specified predicate.
     *
     * @param <T>      The type of elements in the iterable.
     * @param iterable The iterable collection.
     * @param pred     The predicate to filter elements for counting.
     * @return The count of elements that match the given predicate.
     */
    public static <T> int count(Iterable<T> iterable, Predicate<T> pred) {
        Iterator<T> it = iterable.iterator();
        return count(it, pred);
    }

    /**
     * Counts occurrences of elements in the iterator based on a specified predicate.
     *
     * @param <T>      The type of elements in the iterator.
     * @param iterator The iterator over elements.
     * @param pred     The predicate to filter elements for counting.
     * @return The count of elements that match the given predicate.
     */
    public static <T> int count(Iterator<T> iterator, Predicate<T> pred) {
        int count = 0;

        while (iterator.hasNext()) {
            if (pred.predicate(iterator.next())) {
                ++count;
            }
        }

        return count;
    }

    /**
     * Finds an element in the iterator based on a specified value.
     *
     * @param <T>     The type of elements in the iterator.
     * @param iterator The iterator over elements.
     * @param number  The value to find.
     * @return The first element that matches the given value, or null if not found.
     * @throws NullPointerException if the number is null
     */
    public static <T> T find(Iterator<T> iterator, T number) {
        Objects.requireNonNull(number);
        Predicate<T> pred = number::equals;
        return find(iterator, pred);
    }

    /**
     * Finds an element in the array based on a specified value.
     *
     * @param <T>   The type of elements in the array.
     * @param array The array of elements.
     * @param value The value to find.
     * @return The first element that matches the given value, or null if not found.
     */
    public static <T> T find(T[] array, T value) {
        Iterator<T> it = Arrays.stream(array).iterator();
        return find(it, value);
    }

    /**
     * Finds an element in the iterable based on a specified predicate.
     *
     * @param <T>      The type of elements in the iterable.
     * @param iterable The iterable collection.
     * @param pred     The predicate to filter elements for finding.
     * @return The first element that matches the given predicate, or null if not found.
     */
    public static <T> T find(Iterable<T> iterable, Predicate<T> pred) {
        Iterator<T> it = iterable.iterator();
        return find(it, pred);
    }

    /**
     * Finds an element in the array based on a specified predicate.
     *
     * @param <T>   The type of elements in the array.
     * @param arr   The array of elements.
     * @param pred  The predicate to filter elements for finding.
     * @return The first element that matches the given predicate, or null if not found.
     */
    public static <T> T find(T[] arr, Predicate<T> pred) {
        Iterator<T> it = Arrays.stream(arr).iterator();
        return find(it, pred);
    }

    /**
     * Finds an element in the iterator based on a specified predicate.
     *
     * @param <T>      The type of elements in the iterator.
     * @param iterator The iterator over elements.
     * @param pred     The predicate to filter elements for finding.
     * @return The first element that matches the given predicate, or null if not found.
     */
    public static <T> T find(Iterator<T> iterator, Predicate<T> pred) {
        while (iterator.hasNext()) {
            T current = iterator.next();
            if (pred.predicate(current)) {
                return current;
            }
        }
        return null;
    }

    /**
     * Finds an element in the iterable based on a specified value.
     *
     * @param <T>      The type of elements in the iterable.
     * @param iterable The iterable collection.
     * @param value    The value to find.
     * @return The first element that matches the given value, or null if not found.
     */
    public static <T> T find(Iterable<T> iterable, T value) {
        Iterator<T> it = iterable.iterator();
        return find(it, value);
    }

    /**
     * Checks if an element exists in the array based on a specified value.
     *
     * @param <T>   The type of elements in the array.
     * @param array The array of elements.
     * @param value The value to check existence for.
     * @return True if the value exists in the array, otherwise false.
     */
    public static <T> boolean exists(T[] array, T value) {
        Iterator<T> it = Arrays.stream(array).iterator();
        return exists(it, value);
    }

    /**
     * Checks if an element exists in the iterable based on a specified value.
     *
     * @param <T>      The type of elements in the iterable.
     * @param iterable The iterable collection.
     * @param value    The value to check existence for.
     * @return True if the value exists in the iterable, otherwise false.
     */
    public static <T> boolean exists(Iterable<T> iterable, T value) {
        Iterator<T> it = iterable.iterator();
        return exists(it, value);
    }

    /**
     * Checks if an element exists in the iterator based on a specified value.
     *
     * @param <T>      The type of elements in the iterator.
     * @param iterator The iterator over elements.
     * @param value    The value to check existence for.
     * @return True if the value exists in the iterator, otherwise false.
     * @throws NullPointerException if the value is null
     */
    public static <T> boolean exists(Iterator<T> iterator, T value) {
        Objects.requireNonNull(value);
        Predicate<T> pred = value::equals;
        return exists(iterator, pred);
    }

    /**
     * Checks if an element exists in the iterable based on a specified predicate.
     *
     * @param <T>      The type of elements in the iterable.
     * @param iterable The iterable collection.
     * @param pred     The predicate to filter elements for existence check.
     * @return True if an element matching the predicate exists in the iterable, otherwise false.
     */
    public static <T> boolean exists(Iterable<T> iterable, Predicate<T> pred) {
        Iterator<T> it = iterable.iterator();
        return exists(it, pred);
    }

    /**
     * Checks if an element exists in the array based on a specified predicate.
     *
     * @param <T>   The type of elements in the array.
     * @param array The array of elements.
     * @param pred  The predicate to filter elements for existence check.
     * @return True if an element matching the predicate exists in the array, otherwise false.
     */
    public static <T> boolean exists(T[] array, Predicate<T> pred) {
        Iterator<T> it = Arrays.stream(array).iterator();
        return exists(it, pred);
    }

    /**
     * Checks if an element exists in the iterator based on a specified predicate.
     *
     * @param <T>      The type of elements in the iterator.
     * @param iterator The iterator over elements.
     * @param pred     The predicate to filter elements for existence check.
     * @return True if an element matching the predicate exists in the iterator, otherwise false.
     */
    public static <T> boolean exists(Iterator<T> iterator, Predicate<T> pred) {
        while (iterator.hasNext()) {
            if (pred.predicate(iterator.next())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Paginates elements in the array based on a specified predicate, page number, and page size.
     *
     * @param <T>       The type of elements in the array.
     * @param arr       The array of elements.
     * @param page      The page number (starting from 0).
     * @param pageSize  The size of each page.
     * @param pred      The predicate to filter elements for pagination.
     * @return A list containing elements for the specified page based on the predicate.
     */
    public static <T> List<T> paginate(T[] arr, int page, int pageSize, Predicate<T> pred) {
        Iterator<T> i = Arrays.stream(arr).iterator();
        return paginate(i, page, pageSize, pred);
    }

    /**
     * Paginates elements in the iterable based on a specified predicate, page number, and page size.
     *
     * @param <T>       The type of elements in the iterable.
     * @param iterable  The iterable collection.
     * @param page      The page number (starting from 0).
     * @param pageSize  The size of each page.
     * @param pred      The predicate to filter elements for pagination.
     * @return A list containing elements for the specified page based on the predicate.
     */
    public static <T> List<T> paginate(Iterable<T> iterable, int page, int pageSize, Predicate<T> pred) {
        Iterator<T> i = iterable.iterator();
        return paginate(i, page, pageSize, pred);
    }

    /**
     * Paginates elements in the iterator based on a specified predicate, page number, and page size.
     *
     * @param <T>       The type of elements in the iterator.
     * @param iterator  The iterator over elements.
     * @param page      The page number (starting from 0).
     * @param pageSize  The size of each page.
     * @param pred      The predicate to filter elements for pagination.
     * @return A list containing elements for the specified page based on the predicate.
     */
    public static <T> List<T> paginate(Iterator<T> iterator, int page, int pageSize, Predicate<T> pred) {
        List<T> pageResult = new ArrayList<>();
        int count = 0;
        int startIndex = page * pageSize;
        int endIndex = startIndex + pageSize;
        while (iterator.hasNext()) {
            T obj = iterator.next();
            if (pred.predicate(obj)) {
                if (count >= startIndex && count < endIndex) {
                    pageResult.add(obj);
                }
                ++count;
            }
        }
        return pageResult;
    }
}