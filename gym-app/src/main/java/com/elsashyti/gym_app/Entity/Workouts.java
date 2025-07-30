package com.elsashyti.gym_app.Entity;

import com.elsashyti.gym_app.Enum.WorkoutDifficulty;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Table(name = "workouts")
public class Workouts {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "workout_id",unique = true,nullable = false)
    private Integer workout_id;

    @Column(name = "name",nullable = true)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "difficulty",nullable = true)
    private WorkoutDifficulty difficulty;

    @Column(name = "duration_minutes",nullable = true)
    private Integer duration_minutes;

    @Column(name = "description",nullable = true)
    private String description;

    @Column(name = "created_at",nullable = true)
    private LocalDateTime created_at;
}
