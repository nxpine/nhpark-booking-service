package com.nxpine.nhpark.booking.service;

import java.util.List;

import com.nxpine.nhpark.booking.domain.Booking;

public interface BookingService {


	List<Booking> getAllBooking();

    Booking getBookingById(Long id);

    Booking createBooking(Booking newBooking);

    Booking updateBooking(Long id, Booking updatedBooking);

	void deleteBooking(Long id);

	List<Booking> getBookingByCustomerId(Long customerId);

}
	