package com.queue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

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
    public void runWithVirtualThreads() throws InterruptedException {
        AtomicBoolean producerDone = new AtomicBoolean(false);
        Thread producer = Thread.ofVirtual().name("producer").start(()->produce(producerDone));
        Thread consumer = Thread.ofVirtual()
                .name("consumer")
                .start(() -> consume(producerDone));
        producer.join();
        consumer.join();

    }

    private void produce(AtomicBoolean producerDone) {
        try {
            for (CustomerTicket ticket : customerTicketList) {
                long key = ticket.getCustomerId() % 3;
                ticketsToSend.get(key).put(ticket);
                System.out.println("[PROD " + Thread.currentThread() + "] bucket=" + key + " ticket=" + ticket);
                Thread.sleep(150);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            producerDone.set(true);
        }
    }

    private void consume(AtomicBoolean producerDone) {
        try {
            while (!(producerDone.get() && allBucketsEmpty())) {
                for (Map.Entry<Long, ArrayBlockingQueue<CustomerTicket>> entry : ticketsToSend.entrySet()) {
                    CustomerTicket ticket = entry.getValue().poll(200, TimeUnit.MILLISECONDS);
                    if (ticket != null) {
                        System.out.println("[CONS " + Thread.currentThread() + "] sent to customer: bucket="
                                + entry.getKey() + " ticket =" + ticket);
                    }
                }
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private boolean allBucketsEmpty() {
        for (ArrayBlockingQueue<CustomerTicket> q : ticketsToSend.values()) {
            if (!q.isEmpty()) {
                return false;
            }
        }
        return true;
    }


}
