package com.elsashyti.gym_app.Mapper;

import com.elsashyti.gym_app.DTO.MemberDto;
import com.elsashyti.gym_app.Entity.Member;
import com.elsashyti.gym_app.Mapper.MapperInterface.MemberMapperInterface;
import org.springframework.stereotype.Component;

@Component
public class MemberMapper implements MemberMapperInterface {
    @Override
    public MemberDto toDto(Member entity) {
        if (entity == null) {
            return null;
        }
        MemberDto dto = new MemberDto();
        dto.setMember_id(entity.getMember_id());
        dto.setFirst_name(entity.getFirst_name());
        dto.setLast_name(entity.getLast_Name());
        dto.setEmail(entity.getEmail());
        dto.setPhone(entity.getPhone());
        dto.setDate_of_birth(entity.getDate_of_birth());
        dto.setGender(entity.getGender());
        dto.setJoin_date(entity.getJoin_date());
        dto.setMembership_status(entity.getMembership_status());
        dto.setCreated_at(entity.getCreatedAt());
        return dto;

    }

    @Override
    public Member toEntity(MemberDto dto) {
        if (dto == null) {
            return null;
        }
        Member entity = new Member();
        entity.setMember_id(dto.getMember_id());
        entity.setFirst_name(dto.getFirst_name());
        entity.setLast_Name(dto.getLast_name());
        entity.setEmail(dto.getEmail());
        entity.setPhone(dto.getPhone());
        entity.setDate_of_birth(dto.getDate_of_birth());
        entity.setGender(dto.getGender());
        entity.setJoin_date(dto.getJoin_date());
        entity.setMembership_status(dto.getMembership_status());
        entity.setCreatedAt(dto.getCreated_at());
        return entity;
    }
}
