package com.airBnbservice.airBnbApp.service;

import com.airBnbservice.airBnbApp.dto.HotelPriceDto;
import com.airBnbservice.airBnbApp.dto.HotelSearchRequest;
import com.airBnbservice.airBnbApp.entity.Room;
import org.springframework.data.domain.Page;

public interface InventoryService {

    void initializeRoomForAYear(Room room);

    void deleteAllInventories(Room room);

    Page<HotelPriceDto> searchHotels(HotelSearchRequest hotelSearchRequest);
}
