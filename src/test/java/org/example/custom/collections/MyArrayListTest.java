package org.example.custom.collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MyArrayListTest {
    private MyArrayList<String> list;

    @BeforeEach
    void setUp() {
        list = new MyArrayList<>();
    }

    // --- Tests for add ---
    @Test
    void testAddToEmptyListValid() {
        // GIVEN
        // empty list

        // WHEN
        list.add("A");

        // THEN
        assertEquals(1, list.size());
        assertEquals("A", list.get(0));
    }

    @Test
    void testAddToAppendedListValid() {
        // GIVEN
        list.add("A");
        list.add("B");

        // WHEN
        list.add("C");

        // THEN
        assertEquals(3, list.size());
        assertEquals("C", list.get(2));
    }

    @Test
    void testAddWithResizingValid() {
        // GIVEN
        for (int i = 0; i < 10; i++) {
            list.add("Item" + i);
        }

        // WHEN
        list.add("Extra");

        // THEN
        assertEquals(11, list.size());
        assertEquals("Extra", list.get(10));
    }

    // --- Tests for remove ---
    @Test
    void testRemoveValid() {
        // GIVEN
        list.add("A");
        list.add("B");
        list.add("C");

        // WHEN
        list.remove(1);

        // THEN
        assertEquals(2, list.size());
        assertEquals("C", list.get(1));
    }

    @Test
    void testRemoveFromEmptyList() {
        // GIVEN
        // empty list

        // WHEN & THEN
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(0));
    }

    @Test
    void testRemoveWithInvalidIndex() {
        // GIVEN
        list.add("A");

        // WHEN & THEN
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(1));
    }

    //  --- Tests for clear ---
    @Test
    void testClearValid() {
        // GIVEN
        list.add("A");

        // WHEN
        list.clear();

        // THEN
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(0));
    }

    // --- Tests for size ---
    @Test
    void testSizeEmptyList() {
        // GIVEN
        // empty list

        // WHEN
        int size = list.size();

        // THEN
        assertEquals(0, size);
    }

    @Test
    void testSizeListWithElements() {
        // GIVEN
        list.add("A");
        list.add("B");

        // WHEN
        int size = list.size();

        // THEN
        assertEquals(2, size);
    }

    @Test
    void testSizeAfterElementsManipulations() {
        // GIVEN
        list.add("A");
        list.add("B");

        // WHEN
        list.remove(0);

        // THEN
        assertEquals(1, list.size());
    }

    // --- Tests for get ---
    @Test
    void testGetValid() {
        // GIVEN
        list.add("A");
        list.add("B");

        // WHEN
        String value = list.get(1);

        // THEN
        assertEquals("B", value);
    }

    @Test
    void testGetEmptyList() {
        // GIVEN
        // empty list

        // WHEN & THEN
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(0));
    }

    @Test
    void testGetInvalidIndexes() {
        // GIVEN
        list.add("A");

        // WHEN & THEN
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(1));
    }
}
