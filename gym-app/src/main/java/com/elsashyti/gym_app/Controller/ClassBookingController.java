package com.elsashyti.gym_app.Controller;

import com.elsashyti.gym_app.DTO.ClassBookingsDto;
import com.elsashyti.gym_app.Service.ClassBookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/gymapp/classbookings")
public class ClassBookingController {

    @Autowired
    private ClassBookingService classBookingService;

    @GetMapping
    public List<ClassBookingsDto> getAllClassBookings(ClassBookingsDto classBookingsDto) {
        return classBookingService.getAllClassBookings(classBookingsDto);
    }

    @GetMapping("/getClassBookingById/{id}")
    public ClassBookingsDto getClassBookingById(@PathVariable("id") Integer bookingId) {
        return classBookingService.getClassBookingById(bookingId);
    }

    @PostMapping("/createClassBooking")
    public ClassBookingsDto createClassBooking(@Validated @RequestBody ClassBookingsDto classBookingsDto) {
        return classBookingService.createClassBooking(classBookingsDto);
    }

    @PatchMapping("/updateClassBooking/{id}")
    public ClassBookingsDto updateClassBooking(@PathVariable("id") @RequestBody ClassBookingsDto classBookingsDto) {
        return classBookingService.updateClassBooking(classBookingsDto);
    }

    @DeleteMapping("/deleteClassBooking/{id}")
    public ClassBookingsDto deleteClassBooking(@PathVariable("id") Integer bookingId) {
        return classBookingService.deleteClassBooking(bookingId);
    }
}
