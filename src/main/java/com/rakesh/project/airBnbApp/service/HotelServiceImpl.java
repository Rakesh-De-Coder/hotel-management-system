package com.rakesh.project.airBnbApp.service;

import com.rakesh.project.airBnbApp.dto.HotelDto;
import com.rakesh.project.airBnbApp.dto.HotelInfoDto;
import com.rakesh.project.airBnbApp.dto.RoomDto;
import com.rakesh.project.airBnbApp.entity.Hotel;
import com.rakesh.project.airBnbApp.entity.Room;
import com.rakesh.project.airBnbApp.exception.ResourceNotFoundException;
import com.rakesh.project.airBnbApp.repository.HotelRepository;

import com.rakesh.project.airBnbApp.repository.RoomRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
public class HotelServiceImpl implements HotelService {

    private final HotelRepository hotelRepository;
    private final ModelMapper modelMapper;
    private final InventoryService inventoryService;
    private final RoomRepository roomRepository;

    @Override
    public HotelDto CreateNewHotel(HotelDto hotelDto) {
        log.info("Hotel Create New Hotel with mane {}" , hotelDto.getName());
        Hotel hotel= modelMapper.map(hotelDto, Hotel.class);
        hotel.setActive(false);
        hotel=hotelRepository.save(hotel);
        return modelMapper.map(hotel, HotelDto.class);
    }

    @Override
    public HotelDto GetHotelById(Long id) {
        log.info("Hotel Get Hotel with id {}" , id);
        Hotel hotel = hotelRepository
                .findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Hotel Not Found with id " + id));
        return modelMapper.map(hotel, HotelDto.class);
    }

    @Override
    public HotelDto UpdateHotelById(Long id, HotelDto hotelDto) {
        Hotel hotel = hotelRepository
                .findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Hotel Not Found with id " + id));
        modelMapper.map(hotelDto, hotel);
        hotel.setId(id);
        return modelMapper.map(hotelRepository.save(hotel), HotelDto.class);

    }

    @Override
    @Transactional
    public void DeleteHotelById(Long id) {

       Hotel hotel = hotelRepository
                .findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Hotel Not Found with id " + id));

//       TODO : delete the future inventory of this hotel

        for(Room room : hotel.getRooms()){
            inventoryService.deleteAllInventory(room);
            roomRepository.deleteById(room.getId());
        }

        hotelRepository.deleteById(id);


    }

    @Override
    public void activateHotelById(Long id) {
        log.info("Hotel Activate Hotel with id {}" , id);
        Hotel hotel = hotelRepository
                .findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Hotel Not Found with id " + id));
        hotel.setActive(true);

//        TODO :Create inventory for hotel assuming first time activating hotel

        for(Room room : hotel.getRooms()){
            inventoryService.initializeRoomForAYear(room);
        }



    }

    @Override
    public void deactivateHotelById(Long id) {
        log.info("Hotel Deactivate Hotel with id {}" , id);
        Hotel hotel = hotelRepository
                .findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Hotel Not Found with id " + id));
        hotel.setActive(false);

    }

    @Override
    public HotelInfoDto getHotelInfoById(Long hotelId) {

        Hotel hotel = hotelRepository
                .findById(hotelId)
                .orElseThrow(()->new ResourceNotFoundException("Hotel Not Found with id " + hotelId));
        List<RoomDto>rooms= hotel.getRooms()
                .stream()
                .map((element) -> modelMapper.map(element, RoomDto.class))
                .toList();



        return new HotelInfoDto(modelMapper.map(hotel,HotelDto.class),rooms);
    }
}
