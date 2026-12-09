package com.rakesh.project.airBnbApp.service;

import com.rakesh.project.airBnbApp.dto.HotelDto;
import com.rakesh.project.airBnbApp.dto.RoomDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface RoomService {
    RoomDto createRoom(Long hotelId , RoomDto roomDto);
    List<RoomDto> getAllRoomsInHotel(Long hotelId);

    RoomDto getRoomById(Long id);

    void deleteRoomById(Long id);


}
