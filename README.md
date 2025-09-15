<h2>Task 1 - ArrayList<E></h2>

I wrote my own generic class MyArrayList as an analog of the [ArrayList](https://docs.oracle.com/javase/8/docs/api/java/util/ArrayList.html) class.
I used array to store the elements.

<h3>Methods</h3>

- _**add(E value)**_  - adds an element to the end
- _**remove(int index)**_  - removes an element with a specified index
- _**clear()**_ -  clears the collection
- _**size()**_ - returns the size of the collection
- _**get(int index)**_ - returns the element by index

<h2>Task 2 - LinkedList<E></h2>

I wrote my own generic class MyLinkedList as an analog of the [LinkedList](https://docs.oracle.com/javase/8/docs/api/java/util/LinkedList.html) class.
Each element is a separate intermediary object (Node) that stores a reference to the previous and next element of the collection (a doubly linked list).

<h3>Methods</h3>

- _**add(E value)**_  - adds an element to the end
- _**remove(int index)**_  - removes an element with a specified index
- _**clear()**_ -  clears the collection
- _**size()**_ - returns the size of the collection
- _**get(int index)**_ - returns the element by index

<h2>Task 3 - Queue<E></h2>

I wrote my own class MyQueue as an analogue of the [Queue](https://docs.oracle.com/javase/8/docs/api/java/util/Queue.html) class, 
which will work on the FIFO (first-in-first-out) principle.
I did this using Node.

<h3>Methods</h3>

- _**add(E value)**_ - adds an element to the end
- _**clear()**_ - clears the collection
- _**size()**_ - returns the size of the collection
- _**peek()**_ - returns the first element from the queue
- _**poll()**_ - returns the first element from the queue and removes it from the collection

<h2>Task 4 - Stack<E></h2>

I wrote my own class MyStack as an analogue of the [Stack](https://docs.oracle.com/javase/8/docs/api/java/util/Stack.html) class, 
which works on the LIFO (last-in-first-out) principle.
I did this using Node.

<h3>Methods</h3>

- _**push(E value)**_ - adds an element to the end
- _**remove(int index)**_ - removes an element by index
- _**clear()**_ - clears the collection
- _**size()**_ - returns the size of the collection
- _**peek()**_ - returns the first element of the stack
- _**pop()**_ - returns the first element of the stack and removes it from the collection

<h2>Task 5 - HashMap<K,V></h2>

I wrote my MyHashMap class as an analogue of the [HashMap](https://docs.oracle.com/javase/8/docs/api/java/util/HashMap.html) class.
I did this using a singly linked Node. It cannot store two nodes with the same keys.

<h3>Methods</h3>

- _**put(K key, V value)**_ - adds a key + value pair
- _**remove(K key)**_ - removes a pair by key
- _**clear()**_ - clears the collection
- _**size()**_ - returns the size of the collection
- _**get(K key)**_ - returns the value (V value) by key

<h2>In Addition - HashSet\<E\> </h2>

I wrote my MyHashSet class as an analogue of the [HashSet](https://docs.oracle.com/javase/8/docs/api/java/util/HashSet.html) class.
I did this using MyHashMap. It cannot store two identical elements. 

<h3>Methods</h3>

- _**add(E value)**_ - adds an element
- _**remove(E value)**_ - removes an element
- _**clear()**_ - clears the collection
- _**size()**_ - returns the size of the collection