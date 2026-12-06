
package com.ecommerce.Ecommerce.customer.service;

import com.ecommerce.Ecommerce.customer.dto.CustomerProfileResponse;
import com.ecommerce.Ecommerce.customer.dto.UpdateProfileRequest;
import com.ecommerce.Ecommerce.customer.entity.User;
import com.ecommerce.Ecommerce.customer.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerProfileService {

    private final UserRepository userRepository;

    public CustomerProfileResponse getProfile(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException("Customer not found"));

        return CustomerProfileResponse.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .shippingAddress(user.getShippingAddress())
                .build();
    }

    public CustomerProfileResponse updateProfile(
            String email, UpdateProfileRequest request) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException("Customer not found"));

        user.setFullName(request.getFullName());
        user.setPhone(request.getPhone());
        user.setShippingAddress(request.getShippingAddress());

        User updatedUser = userRepository.save(user);

        return CustomerProfileResponse.builder()
                .id(updatedUser.getId())
                .fullName(updatedUser.getFullName())
                .email(updatedUser.getEmail())
                .phone(updatedUser.getPhone())
                .shippingAddress(updatedUser.getShippingAddress())
                .build();
    }
}
