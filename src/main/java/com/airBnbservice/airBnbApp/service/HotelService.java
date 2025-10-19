package com.airBnbservice.airBnbApp.service;

import com.airBnbservice.airBnbApp.dto.HotelDto;
import com.airBnbservice.airBnbApp.dto.HotelInfoDto;


public interface HotelService {
    HotelDto createNewHotel(HotelDto hotelDto);

    HotelDto getHotelById(Long id);

    HotelDto updateHotelById(Long id, HotelDto hotelDto);

    void deleteHotelById(Long id);

    void activateHotel(Long id);

    HotelInfoDto getHotelInfoById(Long hotelId);
}
