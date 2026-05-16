package com.bank.cardordering.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Response containing eligible card products for the given account type and brand")
public class ProductResponse {

    @Schema(description = "Account type used in the query")
    private String accountType;

    @Schema(description = "Bank brand used in the query")
    private String bankBrand;

    @Schema(description = "Total number of eligible products found")
    private int totalProducts;

    @Schema(description = "List of eligible card products")
    private List<CardProduct> eligibleProducts;
}
