package com.queue;

public class CustomerTicket implements Comparable<CustomerTicket>{
    private Long customerId;
    private String ticketId;
    private Priority p;

    CustomerTicket(Long customerId, String ticketId, Priority p) {
        this.customerId = customerId;
        this.ticketId = ticketId;
        this.p = p;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getTicketId() {
        return ticketId;
    }

    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }

    public Priority getP() {
        return p;
    }

    public void setP(Priority p) {
        this.p = p;
    }

    @Override
    public String toString() {
        return "CustomerTicket{" +
                "customerId=" + customerId +
                ", ticketId='" + ticketId + '\'' +
                ", priority=" + p +
                '}';
    }


    @Override
    public int compareTo(CustomerTicket o) {
        return this.p.compareTo(o.p);
    }
}


