package org.example.custom.collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MyLinkedListTest {
    private MyLinkedList<String> list;

    @BeforeEach
    void setUp() {
        list = new MyLinkedList<>();
    }


    // --- Tests for add ---
    @Test
    void testAddToEmptyList() {
        // GIVEN
        // empty list

        // WHEN
        list.add("A");

        // THEN
        assertEquals(1, list.size());
        assertEquals("A", list.get(0));
    }

    @Test
    void testAddMultipleElements() {
        // GIVEN
        // empty list

        // WHEN
        list.add("A");
        list.add("B");
        list.add("C");

        // THEN
        assertEquals(3, list.size());
        assertEquals("A", list.get(0));
        assertEquals("B", list.get(1));
        assertEquals("C", list.get(2));
    }

    // --- Tests for remove ---

    @Test
    void testRemoveFromBeginning() {
        // GIVEN
        list.add("A");
        list.add("B");
        list.add("C");

        // WHEN
        list.remove(0);

        // THEN
        assertEquals(2, list.size());
        assertEquals("B", list.get(0));
        assertEquals("C", list.get(1));
    }

    @Test
    void testRemoveFromEnd() {
        // GIVEN
        list.add("A");
        list.add("B");
        list.add("C");

        // WHEN
        list.remove(2);

        // THEN
        assertEquals(2, list.size());
        assertEquals("A", list.get(0));
        assertEquals("B", list.get(1));
    }

    @Test
    void testRemoveFromMiddle() {
        // GIVEN
        list.add("A");
        list.add("B");
        list.add("C");
        list.add("D");

        // WHEN
        list.remove(1);

        // THEN
        assertEquals(3, list.size());
        assertEquals("A", list.get(0));
        assertEquals("C", list.get(1));
        assertEquals("D", list.get(2));
    }

    @Test
    void testRemoveOnlyElement() {
        // GIVEN
        list.add("A");

        // WHEN
        list.remove(0);

        // THEN
        assertEquals(0, list.size());
    }

    // --- Tests for clear ---
    @Test
    void testClearNonEmptyList() {
        // GIVEN
        list.add("A");
        list.add("B");

        // WHEN
        list.clear();

        // THEN
        assertEquals(0, list.size());
    }

    @Test
    void testClearEmptyList() {
        // GIVEN
        // empty list

        // WHEN
        list.clear();

        // THEN
        assertEquals(0, list.size());
    }

    // --- Tests for size ---
    @Test
    void testSizeAfterMultipleAdds() {
        // GIVEN
        // empty list

        // WHEN
        list.add("A");
        list.add("B");
        list.add("C");

        // THEN
        assertEquals(3, list.size());
    }

    @Test
    void testSizeAfterRemovals() {
        // GIVEN
        list.add("A");
        list.add("B");
        list.add("C");

        // WHEN
        list.remove(1);
        list.remove(0);

        // THEN
        assertEquals(1, list.size());
    }

    // --- Tests for get ---

    @Test
    void testGetWithValidIndex() {
        // GIVEN
        list.add("A");
        list.add("B");
        list.add("C");

        // WHEN & THEN
        assertEquals("A", list.get(0));
        assertEquals("B", list.get(1));
        assertEquals("C", list.get(2));
    }

    @Test
    void testGetWithNegativeIndex() {
        // GIVEN
        list.add("A");

        // WHEN & THEN
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
    }

    @Test
    void testGetWithIndexEqualToSize() {
        // GIVEN
        list.add("A");

        // WHEN & THEN
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(1));
    }

}

