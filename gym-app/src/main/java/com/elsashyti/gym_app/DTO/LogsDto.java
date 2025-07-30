package com.elsashyti.gym_app.DTO;

import jakarta.persistence.criteria.CriteriaBuilder;

import java.time.LocalDateTime;

public class LogsDto {
    private Integer log_id;
    private Integer user_id;
    private String action_type;
    private String action_details;
    private LocalDateTime action_time;

}
