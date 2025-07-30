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
@Table(name = "logs")
public class Logs {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "log_id",nullable = false,unique = true)
    private Integer log_id;

    @Column(name = "user_id",nullable = true)
    private Integer user_id;

    @Column(name = "action_type",nullable = true)
    private String action_type;

    @Column(name = "action_details",nullable = true)
    private String action_details;

    @Column(name = "action_time",nullable = true)
    private LocalDateTime action_time;

}
