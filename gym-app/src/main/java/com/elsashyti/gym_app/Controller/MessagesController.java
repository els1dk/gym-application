package com.elsashyti.gym_app.Controller;

import com.elsashyti.gym_app.DTO.MessagesDto;
import com.elsashyti.gym_app.Service.MessagesService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/gymapp/messages")
public class MessagesController {

    @Autowired
    private MessagesService service;

    @GetMapping
    public List<MessagesDto> getAllMessages() {
        return service.getAllMessages();
    }

    @GetMapping("/getMessagesId/{id}")
    public MessagesDto getMessage(@PathVariable Integer id) {
        return service.getMessageById(id);
    }
    @PostMapping("/create")
    public MessagesDto sendMessage(@Validated @RequestBody MessagesDto messageDto) {
        return service.sendMessage(messageDto);
    }


    @PatchMapping("/update/{id}")
    public MessagesDto updateMessage(@PathVariable("id")@RequestBody MessagesDto messageDto) {
        return service.updateMessage(messageDto);
    }

    @DeleteMapping("/delete/{id}")
    public MessagesDto deleteMessage(@PathVariable("id") Integer id) {
        return service.deleteMessage(id);
    }

    @GetMapping("/conversation/{user1}/{user2}")
    public List<MessagesDto> getConversation(
            @PathVariable Integer user1,
            @PathVariable Integer user2
    ) {
        return service.getConversation(user1, user2);
    }

}
