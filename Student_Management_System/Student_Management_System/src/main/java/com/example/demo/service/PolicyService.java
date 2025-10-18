package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Policy;
import com.example.demo.repository.PolicyRepository;

@Service
public class PolicyService {

    @Autowired
    private PolicyRepository policyRepository;

    public List<Policy> getAllPolicies() {
        return policyRepository.findAll();
    }

    public Policy savePolicy(Policy policy) {
        // Set the creation timestamp if it's a new policy.
        if (policy.getCreatedAt() == null) {
            policy.setCreatedAt(LocalDateTime.now());
        }
        return policyRepository.save(policy);
    }

    public Policy getPolicyById(Long id) {
        return policyRepository.findById(id).orElse(null);
    }

    public void deletePolicyById(Long id) {
        policyRepository.deleteById(id);
    }

    public Policy findByPolicyNumber(String policyNumber) {
        return policyRepository.findByPolicyNumber(policyNumber);
    }
}
