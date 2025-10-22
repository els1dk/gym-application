package com.elsashyti.gym_app.DTO;

import lombok.*;

import java.time.LocalDateTime;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class TrainerAssignmentDto {
    private Integer assignment_id;
    private Integer trainer_id;
    private Integer member_id;
    private LocalDateTime assigned_date;

}
