package com.elsashyti.gym_app.Repository;

import com.elsashyti.gym_app.Entity.Payments;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository extends JpaRepository<Payments,Integer> {
}
