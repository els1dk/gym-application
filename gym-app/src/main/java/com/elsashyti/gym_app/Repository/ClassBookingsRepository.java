package com.elsashyti.gym_app.Repository;

import com.elsashyti.gym_app.Entity.ClassBookings;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClassBookingsRepository extends JpaRepository<ClassBookings, Integer> {

    // Count how many bookings exist for a specific class
    Long countByClass_id(Integer classId);

    // Check if a specific member has already booked a specific class
    boolean existsByClass_idAndMember_id(Integer classId, Integer memberId);
}
