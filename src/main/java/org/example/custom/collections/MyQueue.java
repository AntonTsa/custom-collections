package org.example.custom.collections;

public class MyQueue<E> {
    private static class Node<E> {
        private final E data;
        private Node<E> next;

        Node(E data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node<E> front;
    private Node<E> rear;
    private int size;

    public MyQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    public void add(E element) {
        Node<E> newNode = new Node<>(element);

        if (rear == null) {
            front = newNode;
        } else {
            rear.next = newNode;
        }

        rear = newNode;
        size++;
    }

    public void clear() {
        front = null;
        rear = null;
        size = 0;
    }

    public int size() {
        return size;
    }

    public E peek() {
        if (front == null) {
            throw new IllegalStateException("Queue is empty");
        }
        return front.data;
    }

    public E pull() {
        if (front == null) {
            throw new IllegalStateException("Queue is empty");
        }
        E data = front.data;
        deleteFront();
        return data;
    }

    private void deleteFront() {
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
    }
}
