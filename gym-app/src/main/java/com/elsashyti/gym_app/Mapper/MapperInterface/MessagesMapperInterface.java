package com.elsashyti.gym_app.Mapper.MapperInterface;

import com.elsashyti.gym_app.DTO.MessagesDto;
import com.elsashyti.gym_app.Entity.Messages;

public interface MessagesMapperInterface {
    MessagesDto toDto(Messages entity);
    Messages toEntity(MessagesDto dto);
}
