package com.airBnbservice.airBnbApp.controller;

import com.airBnbservice.airBnbApp.dto.HotelInfoDto;
import com.airBnbservice.airBnbApp.dto.HotelPriceDto;
import com.airBnbservice.airBnbApp.dto.HotelSearchRequest;
import com.airBnbservice.airBnbApp.dto.HotelDto;
import com.airBnbservice.airBnbApp.service.HotelService;
import com.airBnbservice.airBnbApp.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hotels")
@RequiredArgsConstructor
public class HotelBrowserController {

    private final InventoryService inventoryService;
    private final HotelService hotelService;

    @GetMapping("/search")
    public ResponseEntity<Page<HotelPriceDto>> searchHotels(@RequestBody HotelSearchRequest hotelSearchRequest) {
        var page = inventoryService.searchHotels(hotelSearchRequest);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{hotelId}/info")
    public ResponseEntity<HotelInfoDto> getHotelById(@PathVariable Long hotelId) {
        return ResponseEntity.ok(hotelService.getHotelInfoById(hotelId));
    }
}

