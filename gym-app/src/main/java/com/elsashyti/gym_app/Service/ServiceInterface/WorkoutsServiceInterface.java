package com.elsashyti.gym_app.Service.ServiceInterface;

import com.elsashyti.gym_app.DTO.WorkoutsDto;

import java.util.List;

public interface WorkoutsServiceInterface {
    WorkoutsDto createWorkouts(WorkoutsDto workoutsDto);
    List<WorkoutsDto> getAllWorkouts(WorkoutsDto workoutsDto);
    WorkoutsDto getWorkoutsById(Integer idWorkouts);
    WorkoutsDto updateWorkouts(WorkoutsDto workoutsDto);
    WorkoutsDto deleteWorkouts(Integer idWorkouts);
}
