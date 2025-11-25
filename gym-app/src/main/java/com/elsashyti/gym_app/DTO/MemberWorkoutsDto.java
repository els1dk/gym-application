package com.elsashyti.gym_app.DTO;

import lombok.*;

import java.time.LocalDateTime;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class MemberWorkoutsDto {
    private Integer member_workout_id;
    private Integer member_id;
    private Integer workout_id;
    private LocalDateTime assigned_date;
}
