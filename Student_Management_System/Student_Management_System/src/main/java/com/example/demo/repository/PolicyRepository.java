package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Policy;

@Repository
public interface PolicyRepository extends JpaRepository<Policy, Long> {
    /**
     * Custom query to find a policy by its number.
     * This is useful for checking if a policy already exists before adding it.
     * @param policyNumber The policy number to search for.
     * @return The Policy object if found, otherwise null.
     */
    Policy findByPolicyNumber(String policyNumber);
}
