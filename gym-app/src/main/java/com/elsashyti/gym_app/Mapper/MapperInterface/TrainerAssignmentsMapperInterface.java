package com.elsashyti.gym_app.Mapper.MapperInterface;

import com.elsashyti.gym_app.DTO.TrainerAssignmentDto;
import com.elsashyti.gym_app.Entity.TrainerAssignments;

public interface TrainerAssignmentsMapperInterface {
    TrainerAssignmentDto toDto(TrainerAssignments entity);
    TrainerAssignments toEntity(TrainerAssignmentDto dto);
}
