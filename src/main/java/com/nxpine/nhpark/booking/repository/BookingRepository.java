package com.nxpine.nhpark.booking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nxpine.nhpark.booking.domain.Booking;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

	List<Booking> getBookingByCustomerId(Long customerId);
    // Standard CRUD methods are automatically provided by JpaRepository
}
