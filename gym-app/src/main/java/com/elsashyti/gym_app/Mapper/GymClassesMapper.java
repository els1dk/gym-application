package com.elsashyti.gym_app.Mapper;

import com.elsashyti.gym_app.DTO.GymClassesDto;
import com.elsashyti.gym_app.Entity.GymClasses;
import com.elsashyti.gym_app.Mapper.MapperInterface.GymClassesMapperInterface;
import org.springframework.stereotype.Component;

@Component
public class GymClassesMapper implements GymClassesMapperInterface {

    @Override
    public GymClassesDto toDto(GymClasses entity) {
        if (entity == null) {
            return null;
        }

        GymClassesDto dto = new GymClassesDto();
        dto.setClass_id(entity.getClass_id());
        dto.setClass_name(entity.getClass_name());
        dto.setTrainer_id(entity.getTrainer_id());
        dto.setScheduled_date(entity.getScheduled_date());
        dto.setMax_participants(entity.getMax_participants());
        dto.setStatus(entity.getStatus());

        return dto;
    }

    @Override
    public GymClasses toEntity(GymClassesDto dto) {
        if (dto == null) {
            return null;
        }

        GymClasses entity = new GymClasses();
        entity.setClass_id(dto.getClass_id());
        entity.setClass_name(dto.getClass_name());
        entity.setTrainer_id(dto.getTrainer_id());
        entity.setScheduled_date(dto.getScheduled_date());
        entity.setMax_participants(dto.getMax_participants());
        entity.setStatus(dto.getStatus());

        return entity;
    }
}
