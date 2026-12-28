package com.cinebook.service;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.springframework.stereotype.Service;

import com.cinebook.model.BookingRequest;
import com.cinebook.model.BookingResponse;
import com.cinebook.model.Theatre;

import jakarta.annotation.PreDestroy;

@Service
public class BookingService {

	private final Theatre theatre;
	private final ExecutorService executorService = Executors.newFixedThreadPool(3);

	public BookingService(Theatre theatre) {
		this.theatre = theatre;
	}

	public CompletableFuture<BookingResponse> book(BookingRequest request) {
		return CompletableFuture.supplyAsync(() -> {
			boolean booked = theatre.bookTickets(request.getCustomerName().trim(), request.getTickets());

			String message = booked ? "Booking successful!" : "Booking failed. Not enough seats available.";

			return new BookingResponse(booked, message, request.getCustomerName(), request.getTickets(),
					theatre.getAvailableSeats());
		}, executorService);
	}

	@PreDestroy
	public void shutdown() {
		executorService.shutdown();
	}

//	public void simulateBookings(Theatre theatre) {
//		ExecutorService executor = Executors.newFixedThreadPool(3);
//
//		executor.execute(() -> {
//			System.out.println(Thread.currentThread().getName() + " - Customer 1");
//
//			boolean result = theatre.bookTickets(4);
//
//			System.out.println("Customer 1 booking: " + result);
//		});
//
//		executor.execute(() -> {
//			System.out.println(Thread.currentThread().getName() + " - Customer 2");
//			boolean result = theatre.bookTickets(3);
//
//			System.out.println("Customer 2 booking: " + result);
//		});
//
//		executor.execute(() -> {
//			System.out.println(Thread.currentThread().getName() + " - Customer 3");
//			boolean result = theatre.bookTickets(5);
//
//			System.out.println("Customer 3 booking: " + result);
//		});
//
//		executor.shutdown();
//	}
}
