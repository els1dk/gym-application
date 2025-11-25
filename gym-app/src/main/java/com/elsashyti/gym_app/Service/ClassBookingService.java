package com.elsashyti.gym_app.Service;

import com.elsashyti.gym_app.DTO.ClassBookingsDto;
import com.elsashyti.gym_app.Entity.ClassBookings;
import com.elsashyti.gym_app.Entity.GymClasses;
import com.elsashyti.gym_app.Mapper.MapperInterface.ClassBookingsMapperInterface;
import com.elsashyti.gym_app.Repository.ClassBookingsRepository;
import com.elsashyti.gym_app.Repository.GymClassesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClassBookingService {

    @Autowired
    private ClassBookingsMapperInterface mapper;

    @Autowired
    private ClassBookingsRepository classBookingsRepository;


    @Autowired
    private GymClassesRepository gymClassesRepository;

    public ClassBookingsDto createClassBooking(ClassBookingsDto classBookingsDto) {
        // 1. Load class
        GymClasses gymClass = gymClassesRepository.findById(classBookingsDto.getClass_id())
                .orElseThrow(() -> new RuntimeException("Gym class not found"));

        // 2. Count current bookings
        Long currentCount = classBookingsRepository.countByClass_id(classBookingsDto.getClass_id());

        // 3. Compare with max participants
        if (currentCount >= gymClass.getMax_participants()) {
            throw new IllegalArgumentException("Cannot book class: participant limit reached");
        }

        // 4. Save booking
        ClassBookings booking = mapper.toEntity(classBookingsDto);
        return mapper.toDto(classBookingsRepository.save(booking));
    }

    public List<ClassBookingsDto> getAllClassBookings(ClassBookingsDto classBookingsDto) {
        return classBookingsRepository.findAll().stream()
                .map(mapper::toDto)
                .toList();
    }

    public ClassBookingsDto getClassBookingById(Integer bookingId) {
        return classBookingsRepository.findById(bookingId)
                .map(mapper::toDto)
                .orElse(null);
    }

    public ClassBookingsDto updateClassBooking(ClassBookingsDto classBookingsDto) {
        return mapper.toDto(
                classBookingsRepository.save(
                        mapper.toEntity(classBookingsDto)
                )
        );
    }

    public ClassBookingsDto deleteClassBooking(Integer bookingId) {
        ClassBookingsDto deleted = getClassBookingById(bookingId);
        classBookingsRepository.deleteById(bookingId);
        return deleted;
    }
}
