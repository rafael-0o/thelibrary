package com.test.rafael.thelibrary.Repository;

import com.test.rafael.thelibrary.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository <User, Long> {
}
