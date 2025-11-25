package com.elsashyti.gym_app.Service.ServiceInterface;

import com.elsashyti.gym_app.DTO.WorkoutsDto;

import java.util.List;

public interface WorkoutServiceInterface {
    WorkoutsDto createWorkout(WorkoutsDto workoutsDto);
    List<WorkoutsDto> getAllWorkouts(WorkoutsDto workoutsDto);
    WorkoutsDto getWorkoutById(Integer workoutId);
    WorkoutsDto updateWorkout(WorkoutsDto workoutsDto);
    WorkoutsDto deleteWorkout(Integer workoutId);
}
