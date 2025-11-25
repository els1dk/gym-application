package com.elsashyti.gym_app.Service;

import com.elsashyti.gym_app.DTO.MemberWorkoutsDto;
import com.elsashyti.gym_app.Entity.MemberWorkouts;
import com.elsashyti.gym_app.Mapper.MapperInterface.MemberWorkoutsMapperInterface;
import com.elsashyti.gym_app.Repository.MemberWorkoutRepository;
import com.elsashyti.gym_app.Service.ServiceInterface.MemberWorkoutServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberWorkoutsService implements MemberWorkoutServiceInterface {

    @Autowired
    private MemberWorkoutsMapperInterface mapper;

    @Autowired
    private MemberWorkoutRepository memberWorkoutsRepository;

    @Override
    public MemberWorkoutsDto createMemberWorkout(MemberWorkoutsDto memberWorkoutsDto) {
        MemberWorkouts memberWorkouts = mapper.toEntity(memberWorkoutsDto);
        return mapper.toDto(memberWorkoutsRepository.save(memberWorkouts));
    }

    @Override
    public List<MemberWorkoutsDto> getAllMemberWorkouts(MemberWorkoutsDto memberWorkoutsDto) {
        return memberWorkoutsRepository.findAll().stream()
                .map(mapper::toDto)
                .toList();
    }

    @Override
    public MemberWorkoutsDto getMemberWorkoutById(Integer memberWorkoutId) {
        return memberWorkoutsRepository.findById(memberWorkoutId)
                .map(mapper::toDto)
                .orElse(null);
    }

    @Override
    public MemberWorkoutsDto updateMemberWorkout(MemberWorkoutsDto memberWorkoutsDto) {
        return mapper.toDto(
                memberWorkoutsRepository.save(
                        mapper.toEntity(memberWorkoutsDto)
                )
        );
    }

    @Override
    public MemberWorkoutsDto deleteMemberWorkout(Integer memberWorkoutId) {
        MemberWorkoutsDto deleted = getMemberWorkoutById(memberWorkoutId);
        memberWorkoutsRepository.deleteById(memberWorkoutId);
        return deleted;
    }
}
