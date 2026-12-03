package com.daniel.graduation_project.repository.user_repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.daniel.graduation_project.model.user_models.USER_ROLE;
import com.daniel.graduation_project.model.user_models.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    boolean existsByRole(USER_ROLE role);

    boolean existsById(Long id);
}
