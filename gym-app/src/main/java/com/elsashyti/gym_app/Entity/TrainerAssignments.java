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
@Table(name = "trainerassignments")
public class TrainerAssignments {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "assignment_id",unique = true,nullable = false)
    private Integer assignment_id;

    @Column(name = "trainer_id",nullable = true)
    private Integer trainer_id;

    @Column(name = "member_id",nullable = true)
    private Integer member_id;

    @Column(name = "assigned_date",nullable = true)
    private LocalDateTime assigned_date;

}
