package com.elsashyti.gym_app.Controller;

import com.elsashyti.gym_app.DTO.TrainerAssignmentDto;
import com.elsashyti.gym_app.Service.ServiceInterface.TrainerAssignmentsServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/gymapp/trainerassignments")
public class TrainerAssignmentController {

    @Autowired
    private TrainerAssignmentsServiceInterface trainerAssignmentsServiceInterface;

    @GetMapping
    public List<TrainerAssignmentDto> getAllAssignments(TrainerAssignmentDto trainerAssignmentDto) {
        return trainerAssignmentsServiceInterface.getAllAssignments(trainerAssignmentDto);
    }

    @GetMapping("/getAssignmentsById/{id}")
    public TrainerAssignmentDto getAssignmentsById(@PathVariable("id") Integer idAssignments) {
        return trainerAssignmentsServiceInterface.getAssignmentsById(idAssignments);
    }

    @PostMapping("/createAssignments")
    public TrainerAssignmentDto createAssignments(@Validated @RequestBody TrainerAssignmentDto trainerAssignmentDto) {
        return trainerAssignmentsServiceInterface.createAssignments(trainerAssignmentDto);
    }

    @PatchMapping("/updateAssignments/{id}")
    public TrainerAssignmentDto updateAssignments(@PathVariable("id") @RequestBody TrainerAssignmentDto trainerAssignmentDto) {
        return trainerAssignmentsServiceInterface.updateAssignments(trainerAssignmentDto);
    }

    @DeleteMapping("/deleteAssignments/{id}")
    public TrainerAssignmentDto deleteAssignments(@PathVariable("id") Integer idAssignments) {
        return trainerAssignmentsServiceInterface.deleteAssignments(idAssignments);
    }
}
