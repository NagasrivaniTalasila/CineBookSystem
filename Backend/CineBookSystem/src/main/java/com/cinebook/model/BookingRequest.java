package com.cinebook.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class BookingRequest {

	@NotBlank(message = "Customer name is required")
	private String customerName;

	@Min(value = 1, message = "Please book at least one ticket")
	private int tickets;
}
