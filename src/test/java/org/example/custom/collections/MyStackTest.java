package org.example.custom.collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MyStackTest {
    private MyStack<String> stack;

    @BeforeEach
    void setUp() {
        stack = new MyStack<>();
    }

    // --- Tests for push ---
    @Test
    void testPushToEmptyStack() {
        // GIVEN
        // empty stack

        // WHEN
        stack.push("A");

        // THEN
        assertEquals(1, stack.size());
        assertEquals("A", stack.peek());
    }

    @Test
    void testPushToNonEmptyStack() {
        // GIVEN
        stack.push("A");
        stack.push("B");

        // WHEN
        stack.push("C");

        // THEN
        assertEquals(3, stack.size());
        assertEquals("C", stack.peek());
    }

    // --- Tests for remove ---
    @Test
    void testRemoveFromSingleElementStack() {
        // GIVEN
        stack.push("A");

        // WHEN
        stack.remove(0);

        // THEN
        assertEquals(0, stack.size());
    }

    @Test
    void testRemoveFromMultiElementStack() {
        // GIVEN
        stack.push("A");
        stack.push("B");
        stack.push("C");

        // WHEN
        stack.remove(1); // Remove "B"

        // THEN
        assertEquals(2, stack.size());
        assertEquals("C", stack.peek());
    }

    @Test
    void testRemoveWithInvalidIndex() {
        // GIVEN
        stack.push("A");
        stack.push("B");

        // WHEN & THEN
        assertThrows(IndexOutOfBoundsException.class, () -> stack.remove(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> stack.remove(2));
    }

    // --- Tests for clear ---
    @Test
    void testClearNonEmptyStack() {
        // GIVEN
        stack.push("A");
        stack.push("B");

        // WHEN
        stack.clear();

        // THEN
        assertEquals(0, stack.size());
    }

    @Test
    void testClearEmptyStack() {
        // GIVEN
        // empty stack

        // WHEN
        stack.clear();

        // THEN
        assertEquals(0, stack.size());
    }

    // --- Tests for size ---
    @Test
    void testSizeEmptyStack() {
        // GIVEN
        // empty stack

        // WHEN
        int size = stack.size();

        // THEN
        assertEquals(0, size);
    }

    @Test
    void testSizeNonEmptyStack() {
        // GIVEN
        stack.push("A");
        stack.push("B");

        // WHEN
        int size = stack.size();

        // THEN
        assertEquals(2, size);
    }

    @Test
    void testSizeAfterManipulations() {
        // GIVEN
        stack.push("A");
        stack.push("B");

        // WHEN
        stack.remove(0);

        // THEN
        assertEquals(1, stack.size());
    }

    // --- Tests for peek ---
    @Test
    void testPeekNonEmptyStack() {
        // GIVEN
        stack.push("A");
        stack.push("B");

        int sizeBeforePeek = stack.size();

        // WHEN
        String topElement = stack.peek();

        // THEN
        assertEquals("B", topElement);
        assertEquals(sizeBeforePeek, stack.size());
    }

    @Test
    void testPeekEmptyStack() {
        // GIVEN
        // empty stack

        // WHEN & THEN
        assertThrows(IllegalStateException.class, () -> stack.peek());
    }

    // --- Tests for pop ---
    @Test
    void testPopNonEmptyStack() {
        // GIVEN
        stack.push("A");
        stack.push("B");

        int sizeBeforePop = stack.size();

        // WHEN
        String poppedElement = stack.pop();

        // THEN
        assertEquals("B", poppedElement);
        assertEquals(sizeBeforePop - 1, stack.size());
    }

    @Test
    void testPopEmptyStack() {
        // GIVEN
        // empty stack

        // WHEN & THEN
        assertThrows(IllegalStateException.class, () -> stack.pop());
    }
}
