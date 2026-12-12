package com.rakesh.project.airBnbApp.dto;
import com.rakesh.project.airBnbApp.entity.Hotel;
import com.rakesh.project.airBnbApp.entity.Room;
import com.rakesh.project.airBnbApp.entity.User;
import com.rakesh.project.airBnbApp.entity.enums.BookingStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingDto {

    private Long id;
    private Integer roomCount;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private LocalDateTime created;
    private LocalDateTime updated;
    private BookingStatus bookingStatus;
    private Set<GuestDto> guests;
}
