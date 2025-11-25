package com.elsashyti.gym_app.Controller;

import com.elsashyti.gym_app.DTO.WorkoutsDto;
import com.elsashyti.gym_app.Service.ServiceInterface.WorkoutServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/gymapp/workouts")
public class WorkoutsController {

    @Autowired
    private WorkoutServiceInterface workoutServiceInterface;

    @GetMapping
    public List<WorkoutsDto> getAllWorkouts(WorkoutsDto workoutsDto) {
        return workoutServiceInterface.getAllWorkouts(workoutsDto);
    }

    @GetMapping("/getWorkoutById/{id}")
    public WorkoutsDto getWorkoutById(@PathVariable("id") Integer workoutId) {
        return workoutServiceInterface.getWorkoutById(workoutId);
    }

    @PostMapping("/createWorkout")
    public WorkoutsDto createWorkout(@Validated @RequestBody WorkoutsDto workoutsDto) {
        return workoutServiceInterface.createWorkout(workoutsDto);
    }

    @PatchMapping("/updateWorkout/{id}")
    public WorkoutsDto updateWorkout(@PathVariable("id") @RequestBody WorkoutsDto workoutsDto) {
        return workoutServiceInterface.updateWorkout(workoutsDto);
    }

    @DeleteMapping("/deleteWorkout/{id}")
    public WorkoutsDto deleteWorkout(@PathVariable("id") Integer workoutId) {
        return workoutServiceInterface.deleteWorkout(workoutId);
    }
}
