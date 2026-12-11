package com.rakesh.project.airBnbApp.controller;

import com.rakesh.project.airBnbApp.dto.HotelDto;
import com.rakesh.project.airBnbApp.dto.HotelInfoDto;
import com.rakesh.project.airBnbApp.dto.HotelSearchRequestDto;
import com.rakesh.project.airBnbApp.service.HotelService;
import com.rakesh.project.airBnbApp.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hotels")
@RequiredArgsConstructor
public class HotelBrowseController {

    private final InventoryService inventoryService;
    private final HotelService hotelService;

    @GetMapping("/search")
    public ResponseEntity<Page<HotelDto>> searchHotels(@RequestBody HotelSearchRequestDto hotelSearchRequestDto){

        Page<HotelDto> page=inventoryService.searchHotels(hotelSearchRequestDto);

        return ResponseEntity.ok(page);




    }

    @GetMapping("/{hotelId}/info")
    public ResponseEntity<HotelInfoDto> getHotelInfo(@PathVariable("hotelId") Long hotelId){

        return ResponseEntity.ok(hotelService.getHotelInfoById(hotelId));

    }
}
