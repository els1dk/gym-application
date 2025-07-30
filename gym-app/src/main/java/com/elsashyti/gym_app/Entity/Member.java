package com.elsashyti.gym_app.Entity;

import com.elsashyti.gym_app.Enum.MemberGender;
import com.elsashyti.gym_app.Enum.MembershipStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Table(name = "members")
public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name ="member_id",unique = true,nullable = false)
    private Integer member_id;

    @Column(name="first_name",nullable = true)
    private String first_name;
    @Column(name = "last_name", nullable = true)
    private String last_Name;

    @Column(name = "email", nullable = true, unique = true)
    private String email;

    @Column(name = "phone", nullable = true, unique = true)
    private String phone;

    @Column(name = "date_of_birth", nullable = true)
    private Date date_of_birth;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender", nullable = true)
    private MemberGender gender;

    @Column(name = "join_date", nullable = true)
    private Date join_date;

    @Enumerated(EnumType.STRING)
    @Column(name = "membership_status", nullable = true)
    private MembershipStatus membership_status;

    @Column(name = "created_at", nullable = true)
    private LocalDateTime createdAt;

}
