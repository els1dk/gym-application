package com.elsashyti.gym_app.Entity;

import com.elsashyti.gym_app.Enum.GymClassesStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Table(name = "gymclasses")
public class GymClasses {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "class_id",nullable = false,unique = true)
    private Integer class_id;

    @Column(name = "class_name",nullable = true)
    private String class_name;

    @Column(name = "trainer_id",nullable = true)
    private Integer trainer_id;

    @Column(name = "scheduled_date",nullable = true)
    private LocalDateTime scheduled_date;

    @Column(name = "max_participants",nullable = true)
    private Integer max_participants;

    @Enumerated(EnumType.STRING)
    @Column(name = "status",nullable = true)
    private GymClassesStatus status;



}
