package com.scaler.bookmyshowlld.repository;

import com.scaler.bookmyshowlld.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {
    Optional<User> findByEmail(String email);
    User save(User user);
}
// select * from user where email = "*emailId"
//