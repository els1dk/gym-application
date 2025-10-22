package com.elsashyti.gym_app.Service.ServiceInterface;

import com.elsashyti.gym_app.DTO.TrainerAssignmentDto;
import jakarta.persistence.criteria.CriteriaBuilder;

import java.util.List;

public interface TrainerAssignmentsServiceInterface {
    TrainerAssignmentDto createAssignments(TrainerAssignmentDto trainerAssignmentDto);
    TrainerAssignmentDto getAssignmentsById(Integer idAssignments);
    List<TrainerAssignmentDto> getAllAssignments(TrainerAssignmentDto trainerAssignmentDto);
    TrainerAssignmentDto updateAssignments(TrainerAssignmentDto trainerAssignmentDto);
    TrainerAssignmentDto deleteAssignments(Integer idAssignments);

}
