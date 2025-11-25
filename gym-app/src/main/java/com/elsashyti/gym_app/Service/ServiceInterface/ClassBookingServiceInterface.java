package com.elsashyti.gym_app.Service.ServiceInterface;

import com.elsashyti.gym_app.DTO.ClassBookingsDto;

import java.util.List;

public interface ClassBookingServiceInterface {

    ClassBookingsDto createClassBooking(ClassBookingsDto classBookingsDto);

    List<ClassBookingsDto> getAllClassBookings(ClassBookingsDto classBookingsDto);

    ClassBookingsDto getClassBookingById(Integer bookingId);

    ClassBookingsDto updateClassBooking(ClassBookingsDto classBookingsDto);

    ClassBookingsDto deleteClassBooking(Integer bookingId);
}
