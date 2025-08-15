package com.elsashyti.gym_app.DTO;

import com.elsashyti.gym_app.Enum.MemberGender;
import com.elsashyti.gym_app.Enum.MembershipStatus;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Date;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class MemberDto {
    private Integer member_id;
    private String first_name;
    private String last_name;
    private String email;
    private String phone;
    private Date date_of_birth;
    private MemberGender gender;
    private Date join_date;
    private MembershipStatus membership_status;
    private LocalDateTime created_at;


}
