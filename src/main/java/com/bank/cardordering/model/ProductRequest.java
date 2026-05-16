package com.bank.cardordering.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request payload to retrieve eligible card products")
public class ProductRequest {

    @NotBlank(message = "accountType must not be blank")
    @Schema(description = "The customer's account type", example = "PREMIUM",
            allowableValues = {"STANDARD", "PREMIUM", "BUSINESS", "STUDENT"})
    private String accountType;

    @NotBlank(message = "bankBrand must not be blank")
    @Schema(description = "The bank brand identifier", example = "FIRST_NATIONAL",
            allowableValues = {"FIRST_NATIONAL", "METRO_BANK", "CITY_TRUST", "HERITAGE"})
    private String bankBrand;
}
