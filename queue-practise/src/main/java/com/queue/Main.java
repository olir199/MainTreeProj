package com.queue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

public class Main {
    public static int MAX_TICKETS = 20;
    private static List<CustomerTicket> customerTicketList = new ArrayList<>();
    public static void main(String[] args) {
        createRandomTicketsArray();
/*        ArrayDequeLabA arrayDequeLabA = new ArrayDequeLabA(customerTicketList);
        arrayDequeLabA.fifoDeque();
        //arrayDequeLabA.lifoDeque();
        arrayDequeLabA.fifoLinkedList();*/

/*        PriorityQueueLabB priorityQueueLabB = new PriorityQueueLabB(customerTicketList);
        priorityQueueLabB.poolByPriority();*/

/*        PriorityQueueLabB priorityQueueLabB = new PriorityQueueLabB();
        priorityQueueLabB.someTestMethod();*/
        BlockingQueueLabC blockingQueueLabC = new BlockingQueueLabC(customerTicketList);
        try {
            //blockingQueueLabC.runProducerConsumer();
            blockingQueueLabC.runWithVirtualThreads();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }

    private static void createRandomTicketsArray() {
        for (long i = 0; i < Main.MAX_TICKETS; i++) {
            customerTicketList.add(new CustomerTicket(i, UUID.randomUUID().toString(),getRundomPriority()));
        }
    }

    private static Priority getRundomPriority() {
        int priority  = new Random().nextInt(3)+1;
        return switch (priority) {
            case 1 -> Priority.LOW;
            case 2 -> Priority.MEDIUM;
            default -> Priority.HIGH;
        };
    }
}
