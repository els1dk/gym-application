package com.elsashyti.gym_app.Repository;

import com.elsashyti.gym_app.Entity.MemberSubscriptions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MemberSubscriptionRepository extends JpaRepository<MemberSubscriptions,Integer>{
}
