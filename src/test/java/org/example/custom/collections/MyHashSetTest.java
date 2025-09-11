package org.example.custom.collections;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MyHashSetTest {
    private MyHashSet<String> set;

    @BeforeEach
    void setUp() {
        set = new MyHashSet<>();
    }

    // --- Tests for put ---
    @Test
    void testPutNewElement() {
        // GIVEN
        // empty set

        // WHEN
        set.put("A");

        // THEN
        assertEquals(1, set.size());
    }

    @Test
    void testPutExistingElement() {
        // GIVEN
        set.put("A");

        // WHEN
        set.put("A");

        // THEN
        assertEquals(1, set.size());
    }

    @Test
    void testPutMultipleNewElements() {
        // GIVEN
        set.put("A");

        // WHEN
        set.put("B");
        set.put("C");

        // THEN
        assertEquals(3, set.size());
    }

    // --- Tests for remove ---
    @Test
    void testRemoveExistingElement() {
        // GIVEN
        set.put("A");
        set.put("B");

        // WHEN
        set.remove("A");

        // THEN
        assertEquals(1, set.size());
    }

    @Test
    void testRemoveNonExistingElement() {
        // GIVEN
        set.put("A");

        // WHEN
        set.remove("B");

        // THEN
        assertEquals(1, set.size());
    }

    @Test
    void testRemoveAllElements() {
        // GIVEN
        set.put("A");
        set.put("B");

        // WHEN
        set.remove("A");
        set.remove("B");

        // THEN
        assertEquals(0, set.size());
    }

    // --- Tests for clear ---
    @Test
    void testClearNonEmptySet() {
        // GIVEN
        set.put("A");
        set.put("B");

        // WHEN
        set.clear();

        // THEN
        assertEquals(0, set.size());
    }

    @Test
    void testClearEmptySet() {
        // GIVEN
        // empty set

        // WHEN
        set.clear();

        // THEN
        assertEquals(0, set.size());
    }

    // --- Tests for size ---
    @Test
    void testSizeEmptySet() {
        // GIVEN
        // empty set

        // WHEN
        int size = set.size();

        // THEN
        assertEquals(0, size);
    }

    @Test
    void testSizeNonEmptySet() {
        // GIVEN
        set.put("A");
        set.put("B");

        // WHEN
        int size = set.size();

        // THEN
        assertEquals(2, size);
    }

    @Test
    void testSizeAfterManipulations() {
        // GIVEN
        set.put("A");
        set.put("B");

        // WHEN
        set.remove("A");

        // THEN
        assertEquals(1, set.size());
    }
}
