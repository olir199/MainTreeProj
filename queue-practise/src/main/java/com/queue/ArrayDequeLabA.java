package com.queue;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.List;

public class ArrayDequeLabA {
    ArrayDeque<CustomerTicket> arrayDeque = new ArrayDeque();
    LinkedList<CustomerTicket> linkedList = new LinkedList<>();

    ArrayDequeLabA(List<CustomerTicket> customerTicketList) {
        arrayDeque.addAll(customerTicketList);
        linkedList.addAll(customerTicketList);
    }

    public void fifoDeque() {
        System.out.println("Array size :" + arrayDeque.size());
        while (!arrayDeque.isEmpty()) {
            System.out.println(arrayDeque.poll());
        }
        System.out.println("Array size :" + arrayDeque.size());

    }

    public void lifoDeque() {
        System.out.println("Array size :" + arrayDeque.size());
        while (!arrayDeque.isEmpty()) {
            System.out.println(arrayDeque.pollLast());
        }
        System.out.println("Array size :" + arrayDeque.size());

    }


    public void fifoLinkedList() {
        System.out.println("Linked list  size :" + linkedList.size());
        while (!linkedList.isEmpty()) {
            System.out.println(linkedList.poll());
        }
        System.out.println("Array size :" + linkedList.size());

    }



}
