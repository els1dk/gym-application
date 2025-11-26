package com.elsashyti.gym_app.Repository;

import com.elsashyti.gym_app.Entity.Messages;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessagesRepository extends JpaRepository<Messages,Integer> {
    List<Messages> getMessages(Integer sender1,Integer receiver1,
                               Integer sender2,Integer receiver2);

}
