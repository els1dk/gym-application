package com.elsashyti.gym_app.Entity;

import com.elsashyti.gym_app.Enum.PaymentMethod;
import com.elsashyti.gym_app.Enum.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Table(name = "payments")
public class Payments {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "payment_id",unique = true,nullable = false)
    private Integer payment_id;

    @Column(name = "member_id",nullable = true)
    private Integer member_id;

    @Column(name = "amount",nullable = true)
    private Double amount;

    @Column(name = "payment_date",nullable = true)
    private LocalDateTime payment_date;

    @Column(name = "payment_method",nullable = true)
    private PaymentMethod payment_method;

    @Column(name = "status",nullable = true)
    private PaymentStatus status;

}
