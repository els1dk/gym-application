package com.elsashyti.gym_app.Mapper;

import com.elsashyti.gym_app.DTO.MemberShipsDto;
import com.elsashyti.gym_app.Entity.MemberShips;
import com.elsashyti.gym_app.Mapper.MapperInterface.MemberShipsMapperInterface;
import org.springframework.stereotype.Component;

@Component
public class MemberShipsMapper implements MemberShipsMapperInterface {
    @Override
    public MemberShipsDto toDto(MemberShips entity) {
        if (entity == null) {
            return null;
        }
        MemberShipsDto dto=new MemberShipsDto();
        dto.setMembership_id(entity.getMembership_id());
        dto.setName(entity.getName());
        dto.setDuration_months(entity.getDuration_months());
        dto.setPrice(entity.getPrice());
        dto.setDescription(entity.getDescription());
        dto.setCreated_at(entity.getCreated_at());
        return dto;
    }

    @Override
    public MemberShips toEntity(MemberShipsDto dto) {
        if (dto == null) {
            return null;
        }
        MemberShips entity=new MemberShips();
        entity.setMembership_id(dto.getMembership_id());
        entity.setName(dto.getName());
        entity.setDuration_months(dto.getDuration_months());
        entity.setPrice(dto.getPrice());
        entity.setDescription(dto.getDescription());
        entity.setCreated_at(dto.getCreated_at());
        return entity;
    }
}
