package com.elsashyti.gym_app.Mapper.MapperInterface;

import com.elsashyti.gym_app.DTO.MemberShipsDto;
import com.elsashyti.gym_app.Entity.MemberShips;

public interface MemberShipsMapperInterface {
    MemberShipsDto toDto(MemberShips entity);
    MemberShips toEntity(MemberShipsDto dto);
}
