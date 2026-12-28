package com.cinebook.model;

import lombok.Data;

@Data
public class BookingResult {

	private String customerName;
	private int requestedSeats;
	private boolean bookingSuccessful;
	private String message;

	public BookingResult(String customerName, int requestedSeats, boolean bookingSuccessful, String message) {
		this.customerName = customerName;
		this.requestedSeats = requestedSeats;
		this.bookingSuccessful = bookingSuccessful;
		this.message = message;
	}
}
