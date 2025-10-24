package org.example;
public interface MyLinkedList {
    int size();                  // number of elements
    boolean isEmpty();           // true if size() == 0
     void insert_at(int index,int value);
    void addFirst(int value);    // put at the beginning
    void addLast(int value);     // put at the end (you may traverse to the end)

    Integer removeFirst();       // remove and return first value; return null if empty
    Integer removeLast();        // remove and return last value; return null if empty

    boolean contains(int value); // true if value appears in the list
    void clear();                // make the list empty

    void print();                // print values like: 1 -> 2 -> 3
}