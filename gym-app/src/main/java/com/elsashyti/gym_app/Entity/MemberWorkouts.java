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
@Table(name = "memberworkouts")
public class MemberWorkouts {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "member_workout_id", unique = true, nullable = false)
    private Integer member_workout_id;

    @Column(name = "member_id", nullable = true)
    private Integer member_id;

    @Column(name = "workout_id", nullable = true)
    private Integer workout_id;

    @Column(name = "assigned_date", nullable = true)
    private LocalDateTime assigned_date;
}
