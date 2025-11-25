package com.elsashyti.gym_app.Mapper.MapperInterface;

import com.elsashyti.gym_app.DTO.ClassBookingsDto;
import com.elsashyti.gym_app.Entity.ClassBookings;

public interface ClassBookingsMapperInterface {
    ClassBookingsDto toDto(ClassBookings entity);
    ClassBookings toEntity(ClassBookingsDto dto);
}
