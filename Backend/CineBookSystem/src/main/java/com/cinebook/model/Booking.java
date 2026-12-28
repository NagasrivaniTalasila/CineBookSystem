package com.cinebook.model;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class Booking {

	private final String customerName;
    private final int tickets;
    private final LocalDateTime bookedAt;

    public Booking(String customerName, int tickets) {
        this.customerName = customerName;
        this.tickets = tickets;
        this.bookedAt = LocalDateTime.now();
    }
}
