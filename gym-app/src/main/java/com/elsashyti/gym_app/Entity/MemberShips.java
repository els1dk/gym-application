package com.elsashyti.gym_app.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Table(name = "memberships")
public class MemberShips {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "membership_id",unique = true,nullable = false)
    private Integer membership_id;

    @Column(name = "name",nullable = true)
    private String name;

    @Column(name = "duration_months",nullable = true)
    private Integer duration_months;

    @Column(name = "price",nullable = true)
    private Double price;

    @Column(name = "description",nullable = true)
    private String description;

    @Column(name = "created_at",nullable = true)
    private LocalDateTime created_at;
}
