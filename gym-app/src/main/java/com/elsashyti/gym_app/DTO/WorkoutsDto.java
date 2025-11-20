package com.elsashyti.gym_app.DTO;

import com.elsashyti.gym_app.Enum.WorkoutDifficulty;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.*;

import java.time.LocalDateTime;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class WorkoutsDto {
    private Integer workout_id;
    private String name;
    private WorkoutDifficulty difficulty;
    private Integer duration_minutes;
    private String description;
    private LocalDateTime created_at;

}
