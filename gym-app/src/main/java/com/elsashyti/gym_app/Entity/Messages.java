package com.elsashyti.gym_app.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Table(name = "messages")
public class Messages {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "message_id",unique = true,nullable = false)
    private Integer message_id;

    @Column(name = "sender_id",nullable = true)
    private Integer sender_id;

    @Column(name = "receiver_id",nullable = true)
    private Integer receiver_id;

    @Column(name = "message_text",nullable = true)
    private String message_text;

    @Column(name = "sent_at",nullable = true)
    private LocalDateTime sent_at;
}
