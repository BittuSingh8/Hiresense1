package com.hiresense.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.hiresense.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {

    Optional<User> findByEmail(String email);
}