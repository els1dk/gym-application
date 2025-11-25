package com.elsashyti.gym_app.Mapper.MapperInterface;

import com.elsashyti.gym_app.DTO.GymClassesDto;
import com.elsashyti.gym_app.Entity.GymClasses;

public interface GymClassesMapperInterface {
    GymClassesDto toDto(GymClasses entity);
    GymClasses toEntity(GymClassesDto dto);
}
