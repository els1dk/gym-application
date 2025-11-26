package com.elsashyti.gym_app.Service.ServiceInterface;

import com.elsashyti.gym_app.DTO.MessagesDto;

import java.util.List;

public interface MessagesServiceInterface {

    MessagesDto sendMessage(MessagesDto messageDto);

    MessagesDto getMessageById(Integer messageId);

    List<MessagesDto> getAllMessages();

    MessagesDto updateMessage(MessagesDto messageDto);

    MessagesDto deleteMessage(Integer messageId);

    List<MessagesDto> getConversation(Integer user1, Integer user2);

}
