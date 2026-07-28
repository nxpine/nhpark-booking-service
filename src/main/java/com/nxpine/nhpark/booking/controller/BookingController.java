package com.nxpine.nhpark.booking.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nxpine.nhpark.booking.domain.Booking;
import com.nxpine.nhpark.booking.service.BookingService;

@RestController
@RequestMapping("/booking")
@CrossOrigin(origins = "*")
public class BookingController {

	private final BookingService bookingService;

	public BookingController(BookingService bookingService) {
		this.bookingService = bookingService;
	}

	// GET all bookings
	@GetMapping
	public List<Booking> getAll() {
		System.out.print("starting get booking");
		List<Booking> bookings = bookingService.getAllBooking();
		System.out.print("finishing get booking count = " + bookings.size());
		return bookings;
	}

	@GetMapping("/customer/{customerId}")
	public List<Booking> getBookingByCustomerId(@PathVariable Long customerId) {
		return this.bookingService.getBookingByCustomerId(customerId);
	}

	// GET booking by ID
	@GetMapping("/{id}")
	public Booking get(@PathVariable Long id) {
		return this.bookingService.getBookingById(id);
	}

	// Create booking
	@PostMapping
	public Booking create(@RequestBody Booking newBooking) {
		return bookingService.createBooking(newBooking);
	}

	// Update booking
	@PatchMapping("/{id}")
	public Booking update(@PathVariable Long id, @RequestBody Booking updatedBooking) {
		return bookingService.updateBooking(id, updatedBooking);
	}

	// delete customer
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		bookingService.deleteBooking(id);
	}
}
