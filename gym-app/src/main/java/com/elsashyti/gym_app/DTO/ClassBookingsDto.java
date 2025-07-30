package com.elsashyti.gym_app.DTO;

import com.elsashyti.gym_app.Enum.ClassBookingStatus;

import java.time.LocalDateTime;

public class ClassBookingsDto {
    private Integer booking_id;
    private Integer class_id;
    private Integer member_id;
    private LocalDateTime booking_date;
    private ClassBookingStatus status;


}
