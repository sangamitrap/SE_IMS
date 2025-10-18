package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.entity.Policy;
import com.example.demo.service.PolicyService;

@Controller
public class PolicyController {

    @Autowired
    private PolicyService policyService;

    /**
     * Displays the main page with a list of all policies and a form to add new ones.
     * @param model The Spring Model to add attributes to for the view.
     * @return The name of the Thymeleaf template to render.
     */
    @GetMapping("/policies")
    public String listPolicies(Model model) {
        model.addAttribute("policies", policyService.getAllPolicies());
        // Add an empty policy object for the form binding
        model.addAttribute("policy", new Policy());
        return "index"; // Corresponds to src/main/resources/templates/index.html
    }

    /**
     * Handles the submission of the new policy form.
     * @param policy The policy object populated from the form data.
     * @return A redirect instruction to the policy list page.
     */
    @PostMapping("/policies")
    public String savePolicy(@ModelAttribute("policy") Policy policy) {
        policyService.savePolicy(policy);
        return "redirect:/policies";
    }

    /**
     * Handles the deletion of a policy by its ID.
     * @param id The ID of the policy to delete.
     * @return A redirect instruction to the policy list page.
     */
    @GetMapping("/policies/delete/{id}")
    public String deletePolicy(@PathVariable Long id) {
        policyService.deletePolicyById(id);
        return "redirect:/policies";
    }
}
