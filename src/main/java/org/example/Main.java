package org.example;

import org.example.impl.BasicLinkedList;
import org.example.impl.SimpleNode;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//         TODO: create nodes and lists to test your implementation

        // Example skeleton (uncomment after you implement):
         MyLinkedList list = new BasicLinkedList();
         list.addFirst(2);
         list.addFirst(1);
         list.addLast(3);
         list.print(); // Expected: 1 -> 2 -> 3

         Integer first = list.removeFirst();
         Integer last = list.removeLast();
         System.out.println("Removed first: " + first + ", last: " + last);
         ListNode n1 = new SimpleNode(10);
         ListNode n2 = new SimpleNode(20);
         ListNode n3 = new SimpleNode(30);
         n1.setNext(n2);
         n2.setNext(n3);
         MyLinkedList fromHead = new BasicLinkedList(n1);
         fromHead.print(); // Expected: 10 -> 20 -> 30

    }
}