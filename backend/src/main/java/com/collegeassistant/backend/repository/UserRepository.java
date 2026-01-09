package com.collegeassistant.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.collegeassistant.backend.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
