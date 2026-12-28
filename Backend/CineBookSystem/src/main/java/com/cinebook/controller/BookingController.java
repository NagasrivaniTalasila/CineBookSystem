package com.cinebook.controller;

import java.util.concurrent.CompletableFuture;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cinebook.model.BookingRequest;
import com.cinebook.model.BookingResponse;
import com.cinebook.model.Theatre;
import com.cinebook.model.TheatreStatus;
import com.cinebook.service.BookingService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class BookingController {

	private final BookingService bookingService;
	private final Theatre theatre;

	public BookingController(BookingService bookingService, Theatre theatre) {
		this.bookingService = bookingService;
		this.theatre = theatre;
	}

	@GetMapping("/theatre")
	public TheatreStatus getTheatreStatus() {
		return new TheatreStatus(10, theatre.getAvailableSeats(), theatre.getBookings());
	}

	@PostMapping("/bookings")
	public CompletableFuture<ResponseEntity<BookingResponse>> bookTickets(@Valid @RequestBody BookingRequest request) {

		return bookingService.book(request).thenApply(response -> ResponseEntity.ok(response));
	}
}
