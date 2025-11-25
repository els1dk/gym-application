package com.elsashyti.gym_app.Repository;

import com.elsashyti.gym_app.Entity.MemberWorkouts;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MemberWorkoutRepository extends JpaRepository<MemberWorkouts,Integer> {
}
