package com.traffic.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import com.traffic.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

	User findByEmail(String email);

}
 