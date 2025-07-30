package com.elsashyti.gym_app.DTO;

import com.elsashyti.gym_app.Enum.GymClassesStatus;

import java.time.LocalDateTime;

public class GymClassesDto {
    private Integer class_id;
    private String class_name;
    private Integer trainer_id;
    private LocalDateTime scheduled_date;
    private Integer max_participants;
    private GymClassesStatus status;

}
