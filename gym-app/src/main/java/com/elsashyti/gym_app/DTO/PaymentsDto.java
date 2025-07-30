package com.elsashyti.gym_app.DTO;

import com.elsashyti.gym_app.Enum.PaymentMethod;
import com.elsashyti.gym_app.Enum.PaymentStatus;

import java.time.LocalDateTime;

public class PaymentsDto {
    private Integer payment_id;
    private Integer member_id;
    private Double amount;
    private LocalDateTime payment_date;
    private PaymentMethod payment_method;
    private PaymentStatus status;
}
