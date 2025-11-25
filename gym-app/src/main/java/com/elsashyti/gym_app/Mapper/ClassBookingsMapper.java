package com.elsashyti.gym_app.Mapper;

import com.elsashyti.gym_app.DTO.ClassBookingsDto;
import com.elsashyti.gym_app.Entity.ClassBookings;
import com.elsashyti.gym_app.Mapper.MapperInterface.ClassBookingsMapperInterface;
import org.springframework.stereotype.Component;

@Component
public class ClassBookingsMapper implements ClassBookingsMapperInterface {

    @Override
    public ClassBookingsDto toDto(ClassBookings entity) {
        if (entity == null) {
            return null;
        }

        ClassBookingsDto dto = new ClassBookingsDto();
        dto.setBooking_id(entity.getBooking_id());
        dto.setClass_id(entity.getClass_id());
        dto.setMember_id(entity.getMember_id());
        dto.setBooking_date(entity.getBooking_date());
        dto.setStatus(entity.getStatus());

        return dto;
    }

    @Override
    public ClassBookings toEntity(ClassBookingsDto dto) {
        if (dto == null) {
            return null;
        }

        ClassBookings entity = new ClassBookings();
        entity.setBooking_id(dto.getBooking_id());
        entity.setClass_id(dto.getClass_id());
        entity.setMember_id(dto.getMember_id());
        entity.setBooking_date(dto.getBooking_date());
        entity.setStatus(dto.getStatus());

        return entity;
    }
}
