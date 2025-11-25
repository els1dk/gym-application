package com.elsashyti.gym_app.Service.ServiceInterface;

import com.elsashyti.gym_app.DTO.MemberWorkoutsDto;

import java.util.List;

public interface MemberWorkoutServiceInterface {

    MemberWorkoutsDto createMemberWorkout(MemberWorkoutsDto memberWorkoutsDto);

    List<MemberWorkoutsDto> getAllMemberWorkouts(MemberWorkoutsDto memberWorkoutsDto);

    MemberWorkoutsDto getMemberWorkoutById(Integer memberWorkoutId);

    MemberWorkoutsDto updateMemberWorkout(MemberWorkoutsDto memberWorkoutsDto);

    MemberWorkoutsDto deleteMemberWorkout(Integer memberWorkoutId);
}
