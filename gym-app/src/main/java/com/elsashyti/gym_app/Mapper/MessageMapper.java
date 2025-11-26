package com.elsashyti.gym_app.Mapper;

import com.elsashyti.gym_app.DTO.MessagesDto;
import com.elsashyti.gym_app.Entity.Messages;
import com.elsashyti.gym_app.Mapper.MapperInterface.MessagesMapperInterface;
import org.springframework.stereotype.Component;

@Component
public class MessageMapper implements MessagesMapperInterface {

    @Override
    public MessagesDto toDto(Messages entity) {
        if (entity == null) return null;

        MessagesDto dto = new MessagesDto();
        dto.setMessage_id(entity.getMessage_id());
        dto.setSender_id(entity.getSender_id());
        dto.setReceiver_id(entity.getReceiver_id());
        dto.setMessage_text(entity.getMessage_text());
        dto.setSent_at(entity.getSent_at());

        return dto;
    }

    @Override
    public Messages toEntity(MessagesDto dto) {
        if (dto == null) return null;

        Messages entity = new Messages();
        entity.setMessage_id(dto.getMessage_id());
        entity.setSender_id(dto.getSender_id());
        entity.setReceiver_id(dto.getReceiver_id());
        entity.setMessage_text(dto.getMessage_text());
        entity.setSent_at(dto.getSent_at());

        return entity;
    }
}
