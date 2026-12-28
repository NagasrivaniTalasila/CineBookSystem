package com.cinebook.model;

import lombok.Data;

@Data
public class SeatResponse {

	private int totalSeats;
	private int bookedSeats;
	private int availableSeats;

	public SeatResponse(int totalSeats, int bookedSeats, int availableSeats) {
		this.totalSeats = totalSeats;
		this.bookedSeats = bookedSeats;
		this.availableSeats = availableSeats;
	}
}
