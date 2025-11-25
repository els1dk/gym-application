package com.elsashyti.gym_app.Repository;

import com.elsashyti.gym_app.Entity.ClassBookings;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClassBookingsRepository extends JpaRepository<ClassBookings,Integer> {
}
