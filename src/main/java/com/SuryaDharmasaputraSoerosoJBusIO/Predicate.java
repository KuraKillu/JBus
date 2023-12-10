package com.SuryaDharmasaputraSoerosoJBusIO;

/**
 * The Predicate interface represents a functional interface that defines a single method for testing a condition on a given type.
 *
 * @param <T> The type on which the predicate will be applied.
 */
public interface Predicate<T> {
        /**
         * Tests the given condition on the specified type.
         *
         * @param type The type on which the condition is tested.
         * @return True if the condition is satisfied, otherwise false.
         */
        boolean predicate(T type);
}