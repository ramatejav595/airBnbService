package com.airBnbservice.airBnbApp.service;

import com.airBnbservice.airBnbApp.dto.RoomDto;

import java.util.List;


public interface RoomService {

    RoomDto createNewRoom(Long HotelID, RoomDto roomDto);

    List<RoomDto> getAllRoomsInHotel(Long hotelId);

    RoomDto getRoomById(Long roomId);

    void deleteRoomById(Long roomId);
}
