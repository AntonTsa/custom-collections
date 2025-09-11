package org.example.custom.collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MyQueueTest {
    private MyQueue<String> queue;

    @BeforeEach
    void setUp() {
        queue = new MyQueue<>();
    }

    // --- Tests for add ---

    @Test
    void testAddToEmptyQueueValid() {
        // GIVEN
        // empty queue

        // WHEN
        queue.add("A");

        // THEN
        assertEquals(1, queue.size());
        assertEquals("A", queue.peek());
    }

    @Test
    void testAddToAppendedQueueValid() {
        // GIVEN
        queue.add("A");
        queue.add("B");

        // WHEN
        queue.add("C");

        // THEN
        assertEquals(3, queue.size());
        assertEquals("A", queue.peek());
    }

    // --- Tests for clear ---
    @Test
    void testClearNonEmptyQueueValid() {
        // GIVEN
        queue.add("A");
        queue.add("B");

        // WHEN
        queue.clear();

        // THEN
        assertEquals(0, queue.size());
        assertThrows(IllegalStateException.class, () -> queue.peek());
    }

    @Test
    void testClearEmptyQueueValid() {
        // GIVEN
        // empty queue

        // WHEN
        queue.clear();

        // THEN
        assertEquals(0, queue.size());
        assertThrows(IllegalStateException.class, () -> queue.peek());
    }

    // --- Tests for size ---
    @Test
    void testSizeEmptyQueue() {
        // GIVEN
        // empty queue

        // WHEN
        int size = queue.size();

        // THEN
        assertEquals(0, size);
    }

    @Test
    void testSizeNonEmptyQueue() {
        // GIVEN
        queue.add("A");
        queue.add("B");

        // WHEN
        int size = queue.size();

        // THEN
        assertEquals(2, size);
    }

    // --- Tests for peek ---
    @Test
    void testPeekNonEmptyQueueValid() {
        // GIVEN
        queue.add("A");
        queue.add("B");

        // WHEN
        String front = queue.peek();

        // THEN
        assertEquals("A", front);
        assertEquals(2, queue.size());
    }

    @Test
    void testPeekEmptyQueueInvalid() {
        // GIVEN
        // empty queue

        // WHEN & THEN
        assertThrows(IllegalStateException.class, () -> queue.peek());
    }

    // --- Tests for pull ---
    @Test
    void testPullNonEmptyQueueValid() {
        // GIVEN
        queue.add("A");
        queue.add("B");

        // WHEN
        String front = queue.pull();

        // THEN
        assertEquals("A", front);
        assertEquals(1, queue.size());
        assertEquals("B", queue.peek());
    }

    @Test
    void testPullEmptyQueueInvalid() {
        // GIVEN
        // empty queue

        // WHEN & THEN
        assertThrows(IllegalStateException.class, () -> queue.pull());
    }
}
