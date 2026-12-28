package com.cinebook.model;

import lombok.Data;

@Data
public class BookingResponse {

	private final boolean success;
	private final String message;
	private final String customerName;
	private final int tickets;
	private final int availableSeats;

	public BookingResponse(boolean success, String message, String customerName, int tickets, int availableSeats) {
		this.success = success;
		this.message = message;
		this.customerName = customerName;
		this.tickets = tickets;
		this.availableSeats = availableSeats;
	}
}
