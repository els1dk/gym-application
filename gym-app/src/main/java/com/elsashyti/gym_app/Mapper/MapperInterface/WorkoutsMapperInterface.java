package com.elsashyti.gym_app.Mapper.MapperInterface;

import com.elsashyti.gym_app.DTO.WorkoutsDto;
import com.elsashyti.gym_app.Entity.Workouts;

public interface WorkoutsMapperInterface {
    WorkoutsDto toDto(Workouts entity);
    Workouts toEntity(WorkoutsDto dto);
}
