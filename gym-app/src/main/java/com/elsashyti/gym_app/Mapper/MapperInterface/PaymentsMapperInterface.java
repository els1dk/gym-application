package com.elsashyti.gym_app.Mapper.MapperInterface;

import com.elsashyti.gym_app.DTO.PaymentsDto;
import com.elsashyti.gym_app.Entity.Payments;

public interface PaymentsMapperInterface {
    PaymentsDto toDto(Payments entity);
    Payments toEntity(PaymentsDto dto);
}
