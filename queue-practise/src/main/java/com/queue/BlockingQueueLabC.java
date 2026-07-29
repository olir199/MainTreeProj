package com.queue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;

public class BlockingQueueLabC {
    ArrayBlockingQueue<CustomerTicket> queue = new ArrayBlockingQueue<>(3);
    Map<Long,ArrayBlockingQueue<CustomerTicket>> ticketsToSend = new HashMap<Long,ArrayBlockingQueue<CustomerTicket>>();
    List<CustomerTicket> customerTicketList = new ArrayList<CustomerTicket>();

    public void addTickets(List<CustomerTicket> customerTickets){
        customerTicketList.addAll(customerTickets);
    }
    public BlockingQueueLabC(List<CustomerTicket> customerTickets) {
        addTickets(customerTickets);
    }

    public void runProducerConsumer() throws InterruptedException {
        for(int i=0;i<customerTicketList.size();i++){
            final CustomerTicket customerTicket = customerTicketList.get(i);
            long key = customerTicket.getCustomerId() % 3;
            ticketsToSend.put(key,);
            System.out.println("Produced : " + customerTicket.getCustomerId());
            Thread.sleep(150);
        }

    }


}
