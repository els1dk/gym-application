package com.elsashyti.gym_app.DTO;

import lombok.*;

import java.time.LocalDateTime;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class MessagesDto {
    private Integer message_id;
    private Integer sender_id;
    private Integer receiver_id;
    private String message_text;
    private LocalDateTime sent_at;

}
