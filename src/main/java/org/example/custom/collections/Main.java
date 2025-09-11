package org.example.custom.collections;

public class Main {
    public static void main(String[] args) {
        showMyArrayListUsage();
        System.out.println("-----");
        showMyLinkedListUsage();
        System.out.println("-----");
        showMyQueueUsage();
        System.out.println("-----");
        showMyStackUsage();
        System.out.println("-----");
        showMyHashMapUsage();
        System.out.println("-----");
        showMyHashSetUsage();
    }

    private static void showMyArrayListUsage() {
        List<String> list = new MyArrayList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        System.out.println("MyArrayList size: " + list.size());
        System.out.println("Element at index 1: " + list.get(1));
        list.remove(1);
        System.out.println("After removal, size: " + list.size());
        list.clear();
        System.out.println("After clear, size: " + list.size());
    }

    private static void showMyLinkedListUsage() {
        List<String> list = new MyLinkedList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        System.out.println("MyLinkedList size: " + list.size());
        System.out.println("Element at index 1: " + list.get(1));
        list.remove(1);
        System.out.println("After removal, size: " + list.size());
        list.clear();
        System.out.println("After clear, size: " + list.size());
    }

    private static void showMyQueueUsage() {
        MyQueue<String> queue = new MyQueue<>();
        queue.add("A");
        queue.add("B");
        queue.add("C");
        System.out.println("MyQueue size: " + queue.size());
        System.out.println("Pulled element: " + queue.pull());
        System.out.println("After pull, size: " + queue.size());
        System.out.println("Peeked element: " + queue.peek());
        queue.clear();
        System.out.println("After clear, size: " + queue.size());
    }

    private static void showMyStackUsage() {
        MyStack<String> stack = new MyStack<>();
        stack.push("A");
        stack.push("B");
        stack.push("C");
        System.out.println("MyStack size: " + stack.size());
        System.out.println("Popped element: " + stack.pop());
        System.out.println("After pop, size: " + stack.size());
        System.out.println("Peeked element: " + stack.peek());
        stack.clear();
        System.out.println("After clear, size: " + stack.size());
    }

    private static void showMyHashMapUsage() {
        MyHashMap<String, Integer> map = new MyHashMap<>();
        map.put("One", 1);
        map.put("Two", 2);
        map.put("Three", 3);
        System.out.println("MyHashMap size: " + map.size());
        System.out.println("Value for 'Two': " + map.get("Two").get(0));
        map.remove("Two");
        System.out.println("After removal, size: " + map.size());
        System.out.println("Value for 'Two' after removal: " + map.get("Two"));
        map.clear();
        System.out.println("After clear, size: " + map.size());
    }

    private static void showMyHashSetUsage() {
        MyHashSet<String> set = new MyHashSet<>();
        set.put("A");
        set.put("B");
        set.put("C");
        System.out.println("MyHashSet size: " + set.size());
        set.remove("B");
        System.out.println("After removal, size: " + set.size());
        set.clear();
        System.out.println("After clear, size: " + set.size());
    }
}
