package org.example.custom.collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MyHashMapTest {
    private MyHashMap<Integer, String> map;

    @BeforeEach
    void setUp() {
        map = new MyHashMap<>();
    }

    // --- Tests for put ---
    @Test
    void testPutNewKey() {
        // GIVEN
        // empty map

        // WHEN
        map.put(1, "One");

        // THEN
        assertEquals(1, map.size());
        assertEquals("One", map.get(1).get(0));
    }

    @Test
    void testPutExistingKey() {
        // GIVEN
        map.put(1, "One");

        // WHEN
        map.put(1, "Uno");

        // THEN
        assertEquals(1, map.size());
        assertEquals("Uno", map.get(1).get(0));
    }

    // --- Tests for remove ---

    @Test
    void testRemoveExistingKey() {
        // GIVEN
        map.put(1, "One");
        map.put(2, "Two");

        // WHEN
        map.remove(1);

        // THEN
        assertEquals(1, map.size());
        assertThrows(IndexOutOfBoundsException.class, () -> map.get(1).get(0));
    }

    @Test
    void testRemoveNonExistingKey() {
        // GIVEN
        map.put(1, "One");

        // WHEN
        map.remove(2);

        // THEN
        assertEquals(1, map.size());
        assertEquals("One", map.get(1).get(0));
    }

    // --- Tests for clear ---
    @Test
    void testClearNonEmptyMap() {
        // GIVEN
        map.put(1, "One");
        map.put(2, "Two");

        // WHEN
        map.clear();

        // THEN
        assertEquals(0, map.size());
    }

    @Test
    void testClearEmptyMap() {
        // GIVEN
        // empty map

        // WHEN
        map.clear();

        // THEN
        assertEquals(0, map.size());
    }

    // --- Tests for size ---
    @Test
    void testSizeEmptyMap() {
        // GIVEN
        // empty map

        // WHEN
        int size = map.size();

        // THEN
        assertEquals(0, size);
    }

    @Test
    void testSizeNonEmptyMap() {
        // GIVEN
        map.put(1, "One");
        map.put(2, "Two");

        // WHEN
        int size = map.size();

        // THEN
        assertEquals(2, size);
    }

    @Test
    void testSizeAfterManipulations() {
        // GIVEN
        map.put(1, "One");
        map.put(2, "Two");

        // WHEN
        map.remove(1);

        // THEN
        assertEquals(1, map.size());
    }

    // --- Tests for get ---
    @Test
    void testGetExistingKey() {
        // GIVEN
        map.put(1, "One");

        // WHEN
        String value = map.get(1).get(0);

        // THEN
        assertEquals("One", value);
    }

    @Test
    void testGetNonExistingKey() {
        // GIVEN
        map.put(1, "One");

        // WHEN / THEN
        assertThrows(IndexOutOfBoundsException.class, () -> map.get(2).get(0));
    }

    @Test
    void testGetEmptyMap() {
        // GIVEN
        // empty map

        // WHEN / THEN
        assertThrows(IndexOutOfBoundsException.class, () -> map.get(1).get(0));
    }
}
