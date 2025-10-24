package org.example.impl;

import org.example.ListNode;
import org.example.MyLinkedList;

public class BasicLinkedList implements MyLinkedList {
    // TODO: maintain head and size
    private ListNode head;
    private int size;

    public BasicLinkedList() {
        // TODO: initialize an empty list
         head = null;
         size = 0;
    }

    public BasicLinkedList(ListNode head) {
        // TODO: use the given head as the start of the list
         this.head = head;
//         Walk the chain to compute size.
        int newSize=0;
        ListNode current=this.head;
        while (current.getNext()!=null){
            newSize++;
            current=current.getNext();
        }
        this.size=newSize;
    }

    @Override
    public int size() {
        // TODO: return the number of elements
       return this.size;
    }

    @Override
    public boolean isEmpty() {
        // TODO: return true if the list is empty
        return size <= 0;
    }

    @Override
    public void addFirst(int value) {
        // TODO: insert at the beginning
        this.head = new SimpleNode(value, this.head);
        size++;
    }

    @Override
    public void addLast(int value) {
        // TODO: insert at the end
        ListNode node=new SimpleNode(value, null);
        if(this.head==null) {
            this.head = node;
            size++;
            return;
        }
        ListNode current=this.head;
        while (current.getNext()!=null){
            current=current.getNext();
        }
        current.setNext(node);
        size++;
    }

    @Override
    public Integer removeFirst() {
        // TODO: remove and return the first value (or null if empty)
        if(this.head ==null) return null;
        int node=this.head.getValue();
        this.head = this.head.getNext();
        size--;
        return node;
    }

    @Override
    public Integer removeLast() {
        // TODO: remove and return the last value (or null if empty)
        if(this.head==null) {
            return null;
        }
        if(this.head.getNext()==null) {
            int node = head.getValue();
            head = null;
            size--;
            return node;
        }
        ListNode current=this.head;
        while (current.getNext().getNext() != null){
            current=current.getNext();
        }
        int node=current.getNext().getValue();
        current.setNext(null);
        size--;
        return node;
    }

    @Override
    public boolean contains(int value) {
        // TODO: check whether value exists in the list
        if(this.head==null) {
            return false;
        }
        ListNode current=this.head;
        while (current!=null){
            if(current.getValue()==value) return true;
            current=current.getNext();
        }
      return false;

    }

    @Override
    public void clear() {
        // TODO: make the list empty
        this.head = null;
        size = 0;
    }

    @Override
    public void insert_at(int index,int value) {
        if(index < 0 || index > size) {
            return;
        }
        if(index==0) {
            this.addFirst(value);
            return;
        }
        if (index == size) {
            addLast(value);
            return;
        }
        int count=0;
        ListNode current=this.head;
        while (current!=null){
            if(count==index-1){
                ListNode next=current.getNext();
                ListNode node=new SimpleNode(value,next);
                current.setNext(node);
                size++;
                return;
            }
            current=current.getNext();
            count++;
        }

    }

    @Override
    public void print() {
        // TODO: print values like: 1 -> 2 -> 3
        if(this.head==null) {
            System.out.println("Linked List is Empty");
            return;
        }
        ListNode current=this.head;
        while (current!=null){
            System.out.print(current.getValue() );
            current=current.getNext();
            if (current != null) System.out.print(" -> ");
        }
        System.out.println();
    }
}
