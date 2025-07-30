package com.elsashyti.gym_app.Entity;

import com.elsashyti.gym_app.Enum.ClassBookingStatus;
import jakarta.persistence.*;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Table(name = "classbookings")
public class ClassBookings {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "booking_id",nullable = false,unique = true)
    private Integer booking_id;

    @Column(name = "class_id",nullable = true)
    private Integer class_id;

    @Column(name = "member_id",nullable = true)
    private Integer member_id;

    @Column(name = "booking_date",nullable = true)
    private LocalDateTime booking_date;

    @Enumerated(EnumType.STRING)
    @Column(name = "status",nullable = true)
    private ClassBookingStatus status;


}
