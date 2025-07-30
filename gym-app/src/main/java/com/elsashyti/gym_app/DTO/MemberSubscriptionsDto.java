package com.elsashyti.gym_app.DTO;

import com.elsashyti.gym_app.Enum.MemberSubscriptionStatus;

import java.util.Date;

public class MemberSubscriptionsDto {
    private Integer subscription_id;
    private Integer member_id;
    private Integer membership_id;
    private Date start_date;
    private Date end_date;
    private MemberSubscriptionStatus status;

}
