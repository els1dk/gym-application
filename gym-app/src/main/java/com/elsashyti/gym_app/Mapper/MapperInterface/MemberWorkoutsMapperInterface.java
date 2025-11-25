package com.elsashyti.gym_app.Mapper.MapperInterface;

import com.elsashyti.gym_app.DTO.MemberWorkoutsDto;
import com.elsashyti.gym_app.Entity.MemberWorkouts;

public interface MemberWorkoutsMapperInterface {
    MemberWorkoutsDto toDto(MemberWorkouts entity);
    MemberWorkouts toEntity(MemberWorkoutsDto dto);
}
