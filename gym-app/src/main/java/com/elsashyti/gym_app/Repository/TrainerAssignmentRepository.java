package com.elsashyti.gym_app.Repository;

import com.elsashyti.gym_app.Entity.TrainerAssignments;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TrainerAssignmentRepository extends JpaRepository<TrainerAssignments,Integer> {
    boolean existsMember_id(Integer member_id);

}
