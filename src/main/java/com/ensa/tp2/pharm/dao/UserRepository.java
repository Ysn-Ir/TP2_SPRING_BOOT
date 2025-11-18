package com.ensa.tp2.pharm.dao;

import com.ensa.tp2.pharm.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}