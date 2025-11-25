package com.elsashyti.gym_app.Service;

import com.elsashyti.gym_app.DTO.ClassBookingsDto;
import com.elsashyti.gym_app.Entity.ClassBookings;
import com.elsashyti.gym_app.Mapper.MapperInterface.ClassBookingsMapperInterface;
import com.elsashyti.gym_app.Repository.ClassBookingsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClassBookingService {

    @Autowired
    private ClassBookingsMapperInterface mapper;

    @Autowired
    private ClassBookingsRepository classBookingsRepository;

    public ClassBookingsDto createClassBooking(ClassBookingsDto classBookingsDto) {
        ClassBookings entity = mapper.toEntity(classBookingsDto);
        return mapper.toDto(classBookingsRepository.save(entity));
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
