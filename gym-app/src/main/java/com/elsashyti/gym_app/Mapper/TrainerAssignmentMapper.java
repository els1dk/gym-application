package com.elsashyti.gym_app.Mapper;

import com.elsashyti.gym_app.DTO.TrainerAssignmentDto;
import com.elsashyti.gym_app.Entity.TrainerAssignments;
import com.elsashyti.gym_app.Mapper.MapperInterface.TrainerAssignmentsMapperInterface;
import org.springframework.stereotype.Component;

@Component
public class TrainerAssignmentMapper implements TrainerAssignmentsMapperInterface {
    @Override
    public TrainerAssignmentDto toDto(TrainerAssignments entity) {
        if (entity == null) {
            return null;
        }
        TrainerAssignmentDto dto=new TrainerAssignmentDto();
        dto.setAssignment_id(entity.getAssignment_id());
        dto.setTrainer_id(entity.getTrainer_id());
        dto.setMember_id(entity.getMember_id());
        dto.setAssigned_date(entity.getAssigned_date());
        return dto;
    }

    @Override
    public TrainerAssignments toEntity(TrainerAssignmentDto dto) {
        if (dto == null) {
            return null;
        }
        TrainerAssignments entity=new TrainerAssignments();
        entity.setAssignment_id(dto.getAssignment_id());
        entity.setTrainer_id(dto.getTrainer_id());
        entity.setMember_id(dto.getMember_id());
        entity.setAssigned_date(dto.getAssigned_date());
        return entity;
    }
}
