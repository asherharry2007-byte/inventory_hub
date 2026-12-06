
package com.ecommerce.Ecommerce.customer.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CustomerProfileResponse {

    private Long id;
    private String fullName;
    private String email;
    private String phone;
    private String shippingAddress;
}
