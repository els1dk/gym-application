package com.elsashyti.gym_app.Mapper;

import com.elsashyti.gym_app.DTO.MemberWorkoutsDto;
import com.elsashyti.gym_app.Entity.MemberWorkouts;
import com.elsashyti.gym_app.Mapper.MapperInterface.MemberWorkoutsMapperInterface;
import org.springframework.stereotype.Component;

@Component
public class MemberWorkoutsMapper implements MemberWorkoutsMapperInterface {

    @Override
    public MemberWorkoutsDto toDto(MemberWorkouts entity) {
        if (entity == null) {
            return null;
        }

        MemberWorkoutsDto dto = new MemberWorkoutsDto();
        dto.setMember_workout_id(entity.getMember_workout_id());
        dto.setMember_id(entity.getMember_id());
        dto.setWorkout_id(entity.getWorkout_id());
        dto.setAssigned_date(entity.getAssigned_date());

        return dto;
    }

    @Override
    public MemberWorkouts toEntity(MemberWorkoutsDto dto) {
        if (dto == null) {
            return null;
        }

        MemberWorkouts entity = new MemberWorkouts();
        entity.setMember_workout_id(dto.getMember_workout_id());
        entity.setMember_id(dto.getMember_id());
        entity.setWorkout_id(dto.getWorkout_id());
        entity.setAssigned_date(dto.getAssigned_date());

        return entity;
    }
}
