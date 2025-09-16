package com.elsashyti.gym_app.Mapper.MapperInterface;

import com.elsashyti.gym_app.DTO.UsersDto;
import com.elsashyti.gym_app.Entity.Users;

public interface UserMapperInterface {
    UsersDto toDto(Users entity);
    Users toEntity(UsersDto dto);
}
