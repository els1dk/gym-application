package com.elsashyti.gym_app.Repository;

import com.elsashyti.gym_app.Entity.MemberShips;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MemberShipsRepository extends JpaRepository<MemberShips,Integer> {

}
