package com.elsashyti.gym_app.Service;

import com.elsashyti.gym_app.DTO.WorkoutsDto;
import com.elsashyti.gym_app.Entity.Workouts;
import com.elsashyti.gym_app.Mapper.MapperInterface.WorkoutsMapperInterface;
import com.elsashyti.gym_app.Repository.WorkoutsRepository;
import com.elsashyti.gym_app.Service.ServiceInterface.WorkoutsServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkoutsService implements WorkoutsServiceInterface {
    @Autowired
    private WorkoutsMapperInterface mapper;
    @Autowired
    private WorkoutsRepository repository;
    @Override
    public WorkoutsDto createWorkouts(WorkoutsDto workoutsDto) {
        Workouts workouts=mapper.toEntity(workoutsDto);
        return mapper.toDto(repository.save(workouts));
    }

    @Override
    public List<WorkoutsDto> getAllWorkouts(WorkoutsDto workoutsDto) {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    public WorkoutsDto getWorkoutsById(Integer idWorkouts) {
        return repository.findById(idWorkouts).map(mapper::toDto).orElse(null);
    }

    @Override
    public WorkoutsDto updateWorkouts(WorkoutsDto workoutsDto) {
        return mapper.toDto(repository.save(mapper.toEntity(workoutsDto)));
    }

    @Override
    public WorkoutsDto deleteWorkouts(Integer idWorkouts) {
        WorkoutsDto deletedObjects=getWorkoutsById(idWorkouts);
        repository.deleteById(idWorkouts);
        return deletedObjects;
    }
}
