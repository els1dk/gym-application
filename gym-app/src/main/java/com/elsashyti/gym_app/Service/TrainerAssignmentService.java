package com.elsashyti.gym_app.Service;

import com.elsashyti.gym_app.DTO.TrainerAssignmentDto;
import com.elsashyti.gym_app.Entity.TrainerAssignments;
import com.elsashyti.gym_app.Mapper.MapperInterface.TrainerAssignmentsMapperInterface;
import com.elsashyti.gym_app.Repository.TrainerAssignmentRepository;
import com.elsashyti.gym_app.Service.ServiceInterface.TrainerAssignmentsServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class TrainerAssignmentService implements TrainerAssignmentsServiceInterface {
    @Autowired
    private TrainerAssignmentsMapperInterface mapper;
    @Autowired
    private TrainerAssignmentRepository repository;
    @Override
    public TrainerAssignmentDto createAssignments(TrainerAssignmentDto trainerAssignmentDto) {
        TrainerAssignments trainerAssignments=mapper.toEntity(trainerAssignmentDto);
        boolean alrAssigned=repository.existsMember_id(
                trainerAssignments.getMember_id());
        if (alrAssigned){
            throw  new IllegalArgumentException("The trainer is already assigned to a client");
        }
        return mapper.toDto(repository.save(trainerAssignments));
    }

    @Override
    public TrainerAssignmentDto getAssignmentsById(Integer idAssignments) {
        return repository.findById(idAssignments).map(mapper::toDto).orElse(null);
    }

    @Override
    public List<TrainerAssignmentDto> getAllAssignments(TrainerAssignmentDto trainerAssignmentDto) {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    public TrainerAssignmentDto updateAssignments(TrainerAssignmentDto trainerAssignmentDto) {
        return mapper.toDto(repository.save(mapper.toEntity(trainerAssignmentDto)));
    }

    @Override
    public TrainerAssignmentDto deleteAssignments(Integer idAssignments) {
        TrainerAssignmentDto deletedObjects=getAssignmentsById(idAssignments);
        repository.deleteById(idAssignments);
        return deletedObjects;
    }
}
