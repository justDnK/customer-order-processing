package com.daniel.graduation_project.repository.customerCard_repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.daniel.graduation_project.model.user_models.CustomerCard;
import com.daniel.graduation_project.model.user_models.User;

public interface CustomerCardRepository extends JpaRepository<CustomerCard, Long> {
    boolean existsByEmailIgnoreCaseAndUserIsNull(String email);

    Optional<CustomerCard> findByEmailIgnoreCaseAndUserIsNull(String email);
}
