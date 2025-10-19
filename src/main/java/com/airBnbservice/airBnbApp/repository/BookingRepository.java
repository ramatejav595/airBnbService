package com.airBnbservice.airBnbApp.repository;

import com.airBnbservice.airBnbApp.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}
