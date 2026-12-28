package com.cinebook.model;

import java.util.List;

import lombok.Data;

@Data
public class TheatreStatus {
	private final int totalSeats;
	private final int availableSeats;
	private final List<Booking> bookings;

	public TheatreStatus(int totalSeats, int availableSeats, List<Booking> bookings) {
		this.totalSeats = totalSeats;
		this.availableSeats = availableSeats;
		this.bookings = bookings;
	}
}
