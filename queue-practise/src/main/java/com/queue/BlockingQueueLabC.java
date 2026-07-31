package com.queue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;

public class BlockingQueueLabC {
    Map<Long,ArrayBlockingQueue<CustomerTicket>> ticketsToSend = new HashMap<Long,ArrayBlockingQueue<CustomerTicket>>();
    List<CustomerTicket> customerTicketList = new ArrayList<CustomerTicket>();

    public void addTickets(List<CustomerTicket> customerTickets){
        customerTicketList.addAll(customerTickets);
    }
    public BlockingQueueLabC(List<CustomerTicket> customerTickets) {
        addTickets(customerTickets);
        for (long k = 0; k < 3; k++) {
            ticketsToSend.put(k, new ArrayBlockingQueue<>(3));
        }
    }

    public void runProducerConsumer() throws InterruptedException {
        for(int i=0;i<customerTicketList.size();i++){
            final CustomerTicket customerTicket = customerTicketList.get(i);
            long key = customerTicket.getCustomerId() % 3;
            ticketsToSend.get(key).put(customerTicket);
            System.out.println("Produced : bucket=" + key + " id=" + customerTicket.getCustomerId());
            Thread.sleep(150);
        }

    }


}
