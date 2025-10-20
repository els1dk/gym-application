package com.elsashyti.gym_app.DTO;

import com.elsashyti.gym_app.Enum.PaymentMethod;
import com.elsashyti.gym_app.Enum.PaymentStatus;
import lombok.*;

import java.time.LocalDateTime;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class PaymentsDto {
    private Integer payment_id;
    private Integer member_id;
    private Double amount;
    private LocalDateTime payment_date;
    private PaymentMethod payment_method;
    private PaymentStatus status;
}
