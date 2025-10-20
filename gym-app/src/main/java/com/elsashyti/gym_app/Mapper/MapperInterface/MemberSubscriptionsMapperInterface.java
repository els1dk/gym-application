package com.elsashyti.gym_app.Mapper.MapperInterface;

import com.elsashyti.gym_app.DTO.MemberSubscriptionsDto;
import com.elsashyti.gym_app.Entity.MemberSubscriptions;

public interface MemberSubscriptionsMapperInterface {
    MemberSubscriptionsDto toDto(MemberSubscriptions entity);
    MemberSubscriptions toEntity(MemberSubscriptionsDto dto);
}
