package com.elsashyti.gym_app.Mapper;

import com.elsashyti.gym_app.DTO.UsersDto;
import com.elsashyti.gym_app.Entity.Users;
import com.elsashyti.gym_app.Mapper.MapperInterface.UserMapperInterface;
import org.springframework.stereotype.Component;

@Component
public class UserMapper implements UserMapperInterface {
    @Override
    public UsersDto toDto(Users entity) {
        if (entity == null) {
            return null;
        }
        UsersDto dto=new UsersDto();
        dto.setUser_id(entity.getUser_id());
        dto.setFirst_name(entity.getFirst_name());
        dto.setLast_name(entity.getLast_name());
        dto.setEmail(entity.getEmail());
        dto.setPhone(entity.getPhone());
        dto.setRole(entity.getRole());
        dto.setPassword_hash(entity.getPassword_hash());
        dto.setCreated_at(entity.getCreated_at());
        return dto;
    }

    @Override
    public Users toEntity(UsersDto dto) {
        if (dto == null) {
            return null;
        }
        Users entity=new Users();
        entity.setUser_id(dto.getUser_id());
        entity.setFirst_name(dto.getFirst_name());
        entity.setLast_name(dto.getLast_name());
        entity.setEmail(dto.getEmail());
        entity.setPhone(entity.getPhone());
        entity.setRole(dto.getRole());
        entity.setPassword_hash(dto.getPassword_hash());
        entity.setCreated_at(dto.getCreated_at());
        return entity;
    }
}
