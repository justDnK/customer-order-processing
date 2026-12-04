package com.daniel.graduation_project.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.daniel.graduation_project.model.user_models.CustomerCard;
import com.daniel.graduation_project.model.user_models.User;
import com.daniel.graduation_project.repository.customerCard_repository.CustomerCardRepository;


@Service 
public class CustomerCardService {
    private final CustomerCardRepository customerCardRepository;

    public CustomerCardService(CustomerCardRepository customerCardRepository) {
        this.customerCardRepository = customerCardRepository;
    }

    @Transactional 
    public void connectUserAndCustomerCard(User user) {

        CustomerCard customerCard = customerCardRepository
            .findByEmailIgnoreCaseAndUserIsNull(user.getEmail())
            .orElseThrow(() -> new IllegalArgumentException("error: email doesnt exist"));

        customerCard.setUser(user);
    }

    @Transactional
    public void createCustomerCard(User user) {
        CustomerCard customerCard = new CustomerCard(
            user.getName(),
            user.getEmail(),
            0L,
            user
        );

        customerCardRepository.save(customerCard);
    }
}
