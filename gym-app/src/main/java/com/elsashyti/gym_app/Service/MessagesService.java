package com.elsashyti.gym_app.Service;

import com.elsashyti.gym_app.DTO.MessagesDto;
import com.elsashyti.gym_app.Entity.Messages;
import com.elsashyti.gym_app.Mapper.MapperInterface.MessagesMapperInterface;
import com.elsashyti.gym_app.Repository.MessagesRepository;
import com.elsashyti.gym_app.Service.ServiceInterface.MessagesServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessagesService implements MessagesServiceInterface {

    @Autowired
    private MessagesRepository repository;

    @Autowired
    private MessagesMapperInterface mapper;

    @Override
    public MessagesDto sendMessage(MessagesDto messageDto) {
        Messages message = mapper.toEntity(messageDto);
        return mapper.toDto(repository.save(message));
    }

    @Override
    public MessagesDto getMessageById(Integer messageId) {
        return repository.findById(messageId)
                .map(mapper::toDto)
                .orElse(null);
    }

    @Override
    public List<MessagesDto> getAllMessages() {
        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    @Override
    public MessagesDto updateMessage(MessagesDto messageDto) {
        Messages updatedMessage = repository.save(mapper.toEntity(messageDto));
        return mapper.toDto(updatedMessage);
    }

    @Override
    public MessagesDto deleteMessage(Integer messageId) {
        MessagesDto deleted = getMessageById(messageId);
        if (deleted != null) {
            repository.deleteById(messageId);
        }
        return deleted;
    }

    @Override
    public List<MessagesDto> getConversation(Integer user1, Integer user2) {
        return repository
                .getMessages(
                        user1, user2,
                        user2, user1
                )
                .stream()
                .map(mapper::toDto)
                .toList();
    }
}
