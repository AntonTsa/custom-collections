package org.example.custom.collections;

public class MyArrayList<E> implements List<E> {
    private static final int INITIAL_CAPACITY = 10;
    private E[] elements;
    private int size;
    private int capacity;

    @SuppressWarnings("unchecked")
    public MyArrayList() {
        this.capacity = INITIAL_CAPACITY;
        this.elements = (E[]) new Object[capacity];
        this.size = 0;
    }

    @Override
    public void add(E element) {
        if (size == capacity) {
            resize();
        }
        elements[size++] = element;

    }

    @Override
    public void remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        System.arraycopy(elements, index + 1, elements, index, size - index - 1);
        elements[--size] = null;
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        capacity *= 2;
        E[] newElements = (E[]) new Object[capacity];
        System.arraycopy(elements, 0, newElements, 0, size);
        elements = newElements;
    }

    @Override
    @SuppressWarnings("unchecked")
    public void clear() {
        elements = (E[]) new Object[INITIAL_CAPACITY];
        size = 0;
        capacity = INITIAL_CAPACITY;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public E get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        return elements[index];
    }
}
