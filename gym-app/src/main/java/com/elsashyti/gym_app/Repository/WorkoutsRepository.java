package com.elsashyti.gym_app.Repository;

import com.elsashyti.gym_app.Entity.Workouts;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkoutsRepository extends JpaRepository<Workouts,Integer> {

}
