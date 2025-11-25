package com.elsashyti.gym_app.Mapper;

import com.elsashyti.gym_app.DTO.WorkoutsDto;
import com.elsashyti.gym_app.Entity.Workouts;
import com.elsashyti.gym_app.Mapper.MapperInterface.WorkoutsMapperInterface;
import org.springframework.stereotype.Component;

@Component
public class WorkoutsMapper implements WorkoutsMapperInterface {

    @Override
    public WorkoutsDto toDto(Workouts entity) {
        if (entity == null) {
            return null;
        }

        WorkoutsDto dto = new WorkoutsDto();
        dto.setWorkout_id(entity.getWorkout_id());
        dto.setName(entity.getName());
        dto.setDifficulty(entity.getDifficulty());
        dto.setDuration_minutes(entity.getDuration_minutes());
        dto.setDescription(entity.getDescription());
        dto.setCreated_at(entity.getCreated_at());

        return dto;
    }

    @Override
    public Workouts toEntity(WorkoutsDto dto) {
        if (dto == null) {
            return null;
        }

        Workouts entity = new Workouts();
        entity.setWorkout_id(dto.getWorkout_id());
        entity.setName(dto.getName());
        entity.setDifficulty(dto.getDifficulty());
        entity.setDuration_minutes(dto.getDuration_minutes());
        entity.setDescription(dto.getDescription());
        entity.setCreated_at(dto.getCreated_at());

        return entity;
    }
}
