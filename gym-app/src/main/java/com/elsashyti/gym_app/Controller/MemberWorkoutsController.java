package com.elsashyti.gym_app.Controller;

import com.elsashyti.gym_app.DTO.MemberWorkoutsDto;
import com.elsashyti.gym_app.Service.ServiceInterface.MemberWorkoutServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/gymapp/memberworkouts")
public class MemberWorkoutsController {

    @Autowired
    private MemberWorkoutServiceInterface memberWorkoutServiceInterface;

    @GetMapping
    public List<MemberWorkoutsDto> getAllMemberWorkouts(MemberWorkoutsDto memberWorkoutsDto) {
        return memberWorkoutServiceInterface.getAllMemberWorkouts(memberWorkoutsDto);
    }

    @GetMapping("/getMemberWorkoutById/{id}")
    public MemberWorkoutsDto getMemberWorkoutById(@PathVariable("id") Integer memberWorkoutId) {
        return memberWorkoutServiceInterface.getMemberWorkoutById(memberWorkoutId);
    }

    @PostMapping("/createMemberWorkout")
    public MemberWorkoutsDto createMemberWorkout(@Validated @RequestBody MemberWorkoutsDto memberWorkoutsDto) {
        return memberWorkoutServiceInterface.createMemberWorkout(memberWorkoutsDto);
    }

    @PatchMapping("/updateMemberWorkout/{id}")
    public MemberWorkoutsDto updateMemberWorkout(@PathVariable("id") @RequestBody MemberWorkoutsDto memberWorkoutsDto) {
        return memberWorkoutServiceInterface.updateMemberWorkout(memberWorkoutsDto);
    }

    @DeleteMapping("/deleteMemberWorkout/{id}")
    public MemberWorkoutsDto deleteMemberWorkout(@PathVariable("id") Integer memberWorkoutId) {
        return memberWorkoutServiceInterface.deleteMemberWorkout(memberWorkoutId);
    }
}
