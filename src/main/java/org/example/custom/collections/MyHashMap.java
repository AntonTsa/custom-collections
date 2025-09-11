package org.example.custom.collections;

public class MyHashMap<K,V> {
    private static final int INITIAL_CAPACITY = 16;
    private static final float LOAD_FACTOR = 0.75f;

    private Entry<K,V>[] table;
    private int size;
    private int capacity;

    @SuppressWarnings("unchecked")
    public MyHashMap() {
        this.capacity = INITIAL_CAPACITY;
        this.table = new Entry[capacity];
        this.size = 0;
    }

    private static class Entry<K,V> {
        private final K key;
        private final MyArrayList<V> values = new MyArrayList<>();
        private Entry<K,V> next;

        Entry(K key, V value) {
            this.key = key;
            this.values.add(value);
            this.next = null;
        }
    }

    public void put(K key, V value) {
        if (size >= capacity * LOAD_FACTOR) {
            resize();
        }
        int index = getIndex(key);
        Entry<K,V> newEntry = new Entry<>(key, value);
        if (table[index] == null) {
            table[index] = newEntry;
        } else {
            Entry<K,V> current = table[index];
            while (true) {
                if (current.key.equals(key)) {
                    current.values.add(value); // Update existing key
                    return;
                }
                if (current.next == null) {
                    break;
                }
                current = current.next;
            }
            current.next = newEntry;
        }
        size++;
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        capacity *= 2;

        Entry<K,V>[] newTable = new Entry[capacity];
        for (Entry<K,V> entry : table) {
            while (entry != null) {
                int index = getIndex(entry.key);
                Entry<K,V> nextEntry = entry.next;
                entry.next = newTable[index];
                newTable[index] = entry;
                entry = nextEntry;
            }
        }
        table = newTable;
    }

    private int getIndex(K key) {
        return Math.abs(key.hashCode()) % capacity;
    }

    public void remove(K key) {
        int index = getIndex(key);
        Entry<K,V> current = table[index];
        Entry<K,V> prev = null;
        while (current != null) {
            if (current.key.equals(key)) {
                if (prev == null) {
                    table[index] = current.next; // Remove head
                } else {
                    prev.next = current.next; // Bypass the current entry
                }
                size--;
                return;
            }
            prev = current;
            current = current.next;
        }
    }

    @SuppressWarnings("unchecked")
    public void clear() {
        table = new Entry[INITIAL_CAPACITY];
        size = 0;
        capacity = INITIAL_CAPACITY;
    }

    public int size() {
        return size;
    }

    public MyArrayList<V> get(K key) {
        int index = getIndex(key);
        Entry<K,V> current = table[index];
        while (current != null) {
            if (current.key.equals(key)) {
                return current.values;
            }
            current = current.next;
        }
        return null; // Key not found
    }

}
