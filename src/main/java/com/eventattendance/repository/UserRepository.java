package com.eventattendance.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eventattendance.entity.User;
import org.springframework.stereotype.Repository;

import lombok.extern.slf4j.Slf4j;
@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    Optional<User> findByUsername(String username);
}
