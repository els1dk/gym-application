package com.elsashyti.gym_app.Repository;

import com.elsashyti.gym_app.Entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<Users,Integer> {
}
