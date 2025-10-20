package com.elsashyti.gym_app.Mapper;

import com.elsashyti.gym_app.DTO.PaymentsDto;
import com.elsashyti.gym_app.Entity.Payments;
import com.elsashyti.gym_app.Mapper.MapperInterface.PaymentsMapperInterface;
import org.springframework.stereotype.Component;

@Component
public class PaymentMapper implements PaymentsMapperInterface {

    @Override
    public PaymentsDto toDto(Payments entity) {
        if (entity == null) {
            return null;
        }

        PaymentsDto dto = new PaymentsDto();
        dto.setPayment_id(entity.getPayment_id());
        dto.setMember_id(entity.getMember_id());
        dto.setAmount(entity.getAmount());
        dto.setPayment_date(entity.getPayment_date());
        dto.setPayment_method(entity.getPayment_method());
        dto.setStatus(entity.getStatus());

        return dto;
    }

    @Override
    public Payments toEntity(PaymentsDto dto) {
        if (dto == null) {
            return null;
        }

        Payments entity = new Payments();
        entity.setPayment_id(dto.getPayment_id());
        entity.setMember_id(dto.getMember_id());
        entity.setAmount(dto.getAmount());
        entity.setPayment_date(dto.getPayment_date());
        entity.setPayment_method(dto.getPayment_method());
        entity.setStatus(dto.getStatus());

        return entity;
    }
}
