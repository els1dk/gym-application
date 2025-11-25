package com.elsashyti.gym_app.Repository;

import com.elsashyti.gym_app.Entity.Workouts;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkoutRepository extends JpaRepository<Workouts,Integer> {
}
