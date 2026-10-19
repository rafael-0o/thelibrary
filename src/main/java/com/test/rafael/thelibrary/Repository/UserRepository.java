package com.test.rafael.thelibrary.Repository;

import com.test.rafael.thelibrary.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository <User, Long> {
    Optional<UserDetails> findUserByEmail(String email);
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);
}
