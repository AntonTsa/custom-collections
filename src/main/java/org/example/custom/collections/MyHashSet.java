package org.example.custom.collections;

@SuppressWarnings("unchecked")
public class MyHashSet<E> {
    private static final int INITIAL_CAPACITY = 16;
    private static final float LOAD_FACTOR = 0.75f;
    private Entry<E>[] table;
    private int size;
    private int capacity;

    static class Entry<E> {
        E key;
        Entry<E> next;

        Entry(E key) {
            this.key = key;
            this.next = null;
        }
    }

    public MyHashSet() {
        this.capacity = INITIAL_CAPACITY;
        this.table = new Entry[capacity];
        this.size = 0;
    }

    public void add(E key) {
        if ((float) size / capacity >= LOAD_FACTOR) {
            resize();
        }
        int index = getIndex(key);
        Entry<E> newEntry = new Entry<>(key);
        if (table[index] == null) {
            table[index] = newEntry;
            size++;
        } else {
            Entry<E> current = table[index];
            while (true) {
                if (current.key.equals(key)) {
                    return; // Key already exists
                }
                if (current.next == null) {
                    current.next = newEntry; // Add to the end of the chain
                    size++;
                    return;
                }
                current = current.next;
            }
        }
    }

    private int getIndex(E key) {
        return Math.abs(key.hashCode()) % capacity;
    }

    private void resize() {
        int newCapacity = capacity * 2;
        Entry<E>[] newTable = new Entry[newCapacity];
        for (Entry<E> entry : table) {
            while (entry != null) {
                int newIndex = Math.abs(entry.key.hashCode()) % newCapacity;
                Entry<E> nextEntry = entry.next;
                entry.next = newTable[newIndex];
                newTable[newIndex] = entry;
                entry = nextEntry;
            }
        }
        capacity = newCapacity;
        table = newTable;
    }

    public void remove(E key) {
        int index = getIndex(key);
        Entry<E> current = table[index];
        Entry<E> previous = null;
        while (current != null) {
            if (current.key.equals(key)) {
                if (previous == null) {
                    table[index] = current.next; // Remove head of chain
                } else {
                    previous.next = current.next; // Bypass the current entry
                }
                size--;
                return;
            }
            previous = current;
            current = current.next;
        }
    }

    public void clear() {
        table = new Entry[INITIAL_CAPACITY];
        size = 0;
        capacity = INITIAL_CAPACITY;
    }

    public int size() {
        return size;
    }



}
