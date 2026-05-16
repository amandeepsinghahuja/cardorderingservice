package com.bank.cardordering.controller;

import com.bank.cardordering.model.ErrorResponse;
import com.bank.cardordering.model.ProductRequest;
import com.bank.cardordering.model.ProductResponse;
import com.bank.cardordering.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/v1/card-products")
@RequiredArgsConstructor
@Tag(name = "Card Products", description = "Endpoints for retrieving eligible card ordering products")
public class CardProductController {

    private final ProductService productService;

    @Operation(
        summary = "Get eligible card products",
        description = "Returns all active card products available for the given customer account type and bank brand."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Eligible products returned successfully",
            content = @Content(schema = @Schema(implementation = ProductResponse.class))),
        @ApiResponse(responseCode = "400", description = "Invalid request parameters",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "500", description = "Internal server error",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PostMapping("/eligible")
    public ResponseEntity<ProductResponse> getEligibleProducts(
            @Valid @RequestBody ProductRequest request) {

        log.info("Received request for eligible products: {}", request);
        ProductResponse response = productService.getEligibleProducts(request);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Health check", description = "Simple liveness check for the service.")
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Card Ordering Product Service is running");
    }
}
