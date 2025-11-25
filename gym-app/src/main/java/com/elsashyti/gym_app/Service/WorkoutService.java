package com.elsashyti.gym_app.Service;

import com.elsashyti.gym_app.DTO.WorkoutsDto;
import com.elsashyti.gym_app.Entity.Workouts;
import com.elsashyti.gym_app.Mapper.MapperInterface.WorkoutsMapperInterface;
import com.elsashyti.gym_app.Repository.WorkoutRepository;
import com.elsashyti.gym_app.Service.ServiceInterface.WorkoutServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkoutService implements WorkoutServiceInterface {

    @Autowired
    private WorkoutsMapperInterface mapper;

    @Autowired
    private WorkoutRepository workoutsRepository;

    @Override
    public WorkoutsDto createWorkout(WorkoutsDto workoutsDto) {
        Workouts workouts = mapper.toEntity(workoutsDto);
        return mapper.toDto(workoutsRepository.save(workouts));
    }

    @Override
    public List<WorkoutsDto> getAllWorkouts(WorkoutsDto workoutsDto) {
        return workoutsRepository.findAll().stream()
                .map(mapper::toDto)
                .toList();
    }

    @Override
    public WorkoutsDto getWorkoutById(Integer workoutId) {
        return workoutsRepository.findById(workoutId)
                .map(mapper::toDto)
                .orElse(null);
    }

    @Override
    public WorkoutsDto updateWorkout(WorkoutsDto workoutsDto) {
        return mapper.toDto(workoutsRepository.save(mapper.toEntity(workoutsDto)));
    }

    @Override
    public WorkoutsDto deleteWorkout(Integer workoutId) {
        WorkoutsDto deleted = getWorkoutById(workoutId);
        workoutsRepository.deleteById(workoutId);
        return deleted;
    }
}
