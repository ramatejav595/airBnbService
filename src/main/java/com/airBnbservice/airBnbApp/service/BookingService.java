package com.airBnbservice.airBnbApp.service;

import com.airBnbservice.airBnbApp.dto.BookingDto;
import com.airBnbservice.airBnbApp.dto.BookingRequest;
import com.airBnbservice.airBnbApp.dto.GuestDto;

import java.util.List;

public interface BookingService {
      BookingDto initialiseBooking(BookingRequest bookingRequest);
      BookingDto addGuests(Long bookingId, List<GuestDto> guestDtoList);
}
