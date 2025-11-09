package com.youthwise.site.repository;

import com.youthwise.site.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    // Optional: custom query methods like
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);

}
