package com.elsashyti.gym_app.Mapper;

import com.elsashyti.gym_app.DTO.MemberSubscriptionsDto;
import com.elsashyti.gym_app.Entity.MemberSubscriptions;
import com.elsashyti.gym_app.Mapper.MapperInterface.MemberSubscriptionsMapperInterface;
import org.springframework.stereotype.Component;

@Component
public class MemberSubscriptionsMapper implements MemberSubscriptionsMapperInterface {
    @Override
    public MemberSubscriptionsDto toDto(MemberSubscriptions entity) {
        if (entity == null) {
            return null;
        }
        MemberSubscriptionsDto dto=new MemberSubscriptionsDto();
        dto.setSubscription_id(entity.getSubscription_id());
        dto.setMember_id(entity.getMember_id());
        dto.setMembership_id(entity.getMembership_id());
        dto.setStart_date(entity.getStart_date());
        dto.setEnd_date(entity.getEnd_date());
        dto.setStatus(entity.getStatus());
        return dto;
    }

    @Override
    public MemberSubscriptions toEntity(MemberSubscriptionsDto dto) {
        if (dto == null) {
            return null;
        }
        MemberSubscriptions entity=new MemberSubscriptions();
        entity.setSubscription_id(dto.getSubscription_id());
        entity.setMember_id(dto.getMember_id());
        entity.setMembership_id(dto.getMembership_id());
        entity.setStart_date(dto.getStart_date());
        entity.setEnd_date(dto.getEnd_date());
        entity.setStatus(dto.getStatus());
        return entity;
    }
}
