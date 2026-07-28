package com.nxpine.nhpark.booking.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nxpine.nhpark.booking.domain.Booking;
import com.nxpine.nhpark.booking.repository.BookingRepository;
import com.nxpine.nhpark.booking.service.BookingService;

@Service
@Transactional
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;

    public BookingServiceImpl(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    @Override
    public List<Booking> getAllBooking() {
        return bookingRepository.findAll();
    }

    @Override
    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found: " + id));
    }

    @Override
    public Booking createBooking(Booking newBooking) {
        return bookingRepository.save(newBooking);
    }

    @Override
    public Booking updateBooking(Long id, Booking updatedBooking) {
        return bookingRepository.save(updatedBooking);
    }
    @Override
	public void deleteBooking(Long id) {
		bookingRepository.deleteById(id);		
	}

	@Override
	public List<Booking> getBookingByCustomerId(Long customerId) {
		return bookingRepository.getBookingByCustomerId(customerId);
	}
}
