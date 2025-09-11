package org.example.custom.collections;

public class MyHashSet<E> {
    private static final Object DUMMY_VALUE = new Object();
    private final MyHashMap<E, Object> map;

    public MyHashSet() {
        this.map = new MyHashMap<>();
    }

    public void put(E element) {
        map.put(element, DUMMY_VALUE);
    }

    public void remove(E element) {
        map.remove(element);
    }

    public void clear() {
        map.clear();
    }

    public int size() {
        return map.size();
    }
}
