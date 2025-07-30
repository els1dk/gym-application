package com.elsashyti.gym_app.Entity;

import com.elsashyti.gym_app.Enum.MemberSubscriptionStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Table(name = "membersubscriptions")
public class MemberSubscriptions {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "subscription_id",unique = true,nullable = false)
    private Integer subscription_id;

    @Column(name = "member_id",nullable = true)
    private Integer member_id;

    @Column(name = "membership_id", nullable = true)
    private Integer membership_id;

    @Column(name = "start_date", nullable = true)
    private Date start_date;

    @Column(name = "end_date", nullable = true)
    private Date end_date;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = true)
    private MemberSubscriptionStatus status;

}
