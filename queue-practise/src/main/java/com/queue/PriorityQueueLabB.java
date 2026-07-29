package com.queue;

import java.util.List;
import java.util.PriorityQueue;

public class PriorityQueueLabB {
    PriorityQueue<CustomerTicket> queue= new  PriorityQueue();

    /*PriorityQueue<String> p = new PriorityQueue();
    public void someTestMethod(){
        p.offer("d");
        p.add("a");
        p.offer("z");
        p.offer("b");
        p.offer("w");

        while (!p.isEmpty()) {
            System.out.println(p.poll());
        }


    }*/

    PriorityQueueLabB(List customerTickets) {
        queue.addAll(customerTickets);
    }

    public void poolByPriority(){
        //First print all to see
       // queue.stream().forEach(System.out::println);
        //now lets print by priority :
        while(!queue.isEmpty()){
            System.out.println(queue.poll());
        }

    }
}
