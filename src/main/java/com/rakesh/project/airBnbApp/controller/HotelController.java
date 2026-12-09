package com.rakesh.project.airBnbApp.controller;

import com.rakesh.project.airBnbApp.dto.HotelDto;
import com.rakesh.project.airBnbApp.entity.Hotel;
import com.rakesh.project.airBnbApp.service.HotelService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/hotels")
@RequiredArgsConstructor
@Slf4j
public class HotelController {

    private final HotelService hotelService;

    @PostMapping
    public ResponseEntity<HotelDto> createHotel(@RequestBody HotelDto hotelDto) {
        log.info("Attempting to create hotel with name {}", hotelDto.getName());
        HotelDto hotelDto1=hotelService.CreateNewHotel(hotelDto);
        return new ResponseEntity<>(hotelDto1, HttpStatus.CREATED);
    }

    @GetMapping("/{hotelId}")
    public ResponseEntity<HotelDto> getHotelById(@PathVariable("hotelId") Long hotelId) {
        log.info("Attempting to get hotel with id {}", hotelId);
        return new ResponseEntity<>(hotelService.GetHotelById(hotelId),HttpStatus.OK);
    }

    @PutMapping("/{hotelId}")
    public ResponseEntity<HotelDto> updateHotelById(@PathVariable("hotelId") Long hotelId, @RequestBody HotelDto hotelDto) {
        log.info("Attempting to update hotel with id {}", hotelId);
        return new ResponseEntity<>(hotelService.UpdateHotelById(hotelId,hotelDto),HttpStatus.OK);
    }

    @DeleteMapping("/{hotelId}")
    public ResponseEntity<Void>  deleteHotelById(@PathVariable("hotelId") Long hotelId) {
        log.info("Attempting to delete hotel with id {}", hotelId);
        hotelService.DeleteHotelById(hotelId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PatchMapping("/{hotelId}")
    public ResponseEntity<Void> activateHotelById(@PathVariable("hotelId") Long hotelId) {
        log.info("Attempting to activate hotel with id {}", hotelId);
        hotelService.activateHotelById(hotelId);
        return new ResponseEntity<>(HttpStatus.OK);
    }




}

