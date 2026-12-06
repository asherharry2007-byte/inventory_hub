
package com.ecommerce.Ecommerce.customer.controller;

import com.ecommerce.Ecommerce.customer.dto.CustomerProfileResponse;
import com.ecommerce.Ecommerce.customer.dto.UpdateProfileRequest;
import com.ecommerce.Ecommerce.customer.service.CustomerProfileService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customer/profile")
@RequiredArgsConstructor
public class CustomerProfileController {

    private final CustomerProfileService profileService;

    @GetMapping
    public ResponseEntity<CustomerProfileResponse> getProfile(
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                profileService.getProfile(email));
    }

    @PutMapping
    public ResponseEntity<CustomerProfileResponse> updateProfile(
            Authentication authentication,
            @Valid @RequestBody UpdateProfileRequest request) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                profileService.updateProfile(email, request));
    }
}
