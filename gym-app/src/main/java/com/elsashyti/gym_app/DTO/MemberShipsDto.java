package com.elsashyti.gym_app.DTO;

import lombok.*;

import java.time.LocalDateTime;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class MemberShipsDto {
    private Integer membership_id;
    private String name;
    private Integer duration_months;
    private Double price;
    private String description;
    private LocalDateTime created_at;

}
