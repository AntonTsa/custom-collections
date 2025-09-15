package org.example.custom.collections;

@SuppressWarnings("unchecked")
public class MyHashMap<K,V> {
    private static final int INITIAL_CAPACITY = 16;
    private static final float LOAD_FACTOR = 0.75f;

    private Entry<K,V>[] table;
    private int size;
    private int capacity;
    private int threshold;

    static class Entry<K,V> {
        K key;
        V value;
        Entry<K,V> next;

        Entry(K key, V value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

    public MyHashMap() {
        this.capacity = INITIAL_CAPACITY;
        this.table = new Entry[capacity];
        this.size = 0;
        this.threshold = (int) (capacity * LOAD_FACTOR);
    }

    public void put(K key, V value) {
        if (size >= threshold) {
            resize();
        }
        int index = getIndex(key);
        Entry<K,V> newEntry = new Entry<>(key, value);
        if (table[index] == null) {
            table[index] = newEntry;
            size++;
        } else {
            Entry<K,V> current = table[index];
            while (true) {
                if (current.key.equals(key)) {
                    current.value = value; // Update existing key
                    return;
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

    public V get(K key) {
        int index = getIndex(key);
        Entry<K,V> current = table[index];
        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }
        return null; // Key not found
    }

    public void remove(K key) {
        int index = getIndex(key);
        Entry<K,V> current = table[index];
        Entry<K,V> previous = null;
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
        threshold = (int) (capacity * LOAD_FACTOR);
    }

    public int size() {
        return size;
    }
    private int getIndex(K key) {
        return Math.abs(key.hashCode()) % capacity;
    }

    private void resize() {
        capacity *= 2;
        threshold = (int) (capacity * LOAD_FACTOR);
        Entry<K,V>[] oldTable = table;
        table = new Entry[capacity];
        size = 0;

        for (Entry<K,V> entry : oldTable) {
            while (entry != null) {
                put(entry.key, entry.value);
                entry = entry.next;
            }
        }
    }
}
