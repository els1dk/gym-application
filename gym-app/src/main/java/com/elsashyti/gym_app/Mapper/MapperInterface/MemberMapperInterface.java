package com.elsashyti.gym_app.Mapper.MapperInterface;

import com.elsashyti.gym_app.DTO.MemberDto;
import com.elsashyti.gym_app.Entity.Member;

public interface MemberMapperInterface {
    MemberDto toDto(Member entity);
    Member toEntity(MemberDto dto);

}
