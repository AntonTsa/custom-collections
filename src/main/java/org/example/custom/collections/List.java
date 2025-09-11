package org.example.custom.collections;

/**
 * A simple generic List interface defining basic list operations.
 *
 * @param <E> the type of elements in this list
 */
public interface List<E> {

    void add(E element);

    void remove(int index);

    void clear();

    int size();

    E get(int index);
}
