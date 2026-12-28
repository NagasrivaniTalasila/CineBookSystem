package com.cinebook.model;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import org.springframework.stereotype.Component;

@Component
public class Theatre {

	private int availableSeats = 10;
	private final List<Booking> bookings = new CopyOnWriteArrayList<>();

	// Only one thread at a time can check availability and update the seats.
	public synchronized boolean bookTickets(String customerName, int tickets) {
		if (tickets <= 0 || tickets > availableSeats) {
			return false;
		}

		// Simulates a small booking operation so concurrent requests are easier to
		// observe.
		try {
			Thread.sleep(300);
		} catch (InterruptedException exception) {
			Thread.currentThread().interrupt();
			return false;
		}

		availableSeats -= tickets;
		bookings.add(new Booking(customerName, tickets));
		return true;
	}

	public synchronized int getAvailableSeats() {
		return availableSeats;
	}

	public List<Booking> getBookings() {
		return List.copyOf(bookings);
	}
}
