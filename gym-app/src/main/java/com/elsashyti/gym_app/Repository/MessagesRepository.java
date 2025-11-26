package com.elsashyti.gym_app.Repository;

import com.elsashyti.gym_app.Entity.Messages;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MessagesRepository extends JpaRepository<Messages,Integer> {
}
