package org.example.impl;

import org.example.ListNode;

public class SimpleNode implements ListNode {
    // TODO: add fields
    private int value;
    private ListNode next;

    public SimpleNode(int value ,ListNode next) {
        // TODO: initialize fields
         this.value = value;
         this.next = next;
    }
    public SimpleNode(int value ) {
        // TODO: initialize fields
        this.value = value;
        this.next = null;
    }

    @Override
    public int getValue() {
        // TODO: return the node's value
        return value;
    }

    @Override
    public void setValue(int value) {
        // TODO: set the node's value
        this.value=value;
    }

    @Override
    public ListNode getNext() {
        // TODO: return the next node
        return next;
    }

    @Override
    public void setNext(ListNode next) {
        // TODO: set the next node
        this.next=next;
    }
}