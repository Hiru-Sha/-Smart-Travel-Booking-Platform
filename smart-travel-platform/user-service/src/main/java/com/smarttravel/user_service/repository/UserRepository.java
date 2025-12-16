package com.smarttravel.user_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.smarttravel.user_service.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
