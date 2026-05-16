package com.bank.cardordering;

import com.bank.cardordering.model.CardProduct;
import com.bank.cardordering.model.ProductCatalog;
import com.bank.cardordering.model.ProductRequest;
import com.bank.cardordering.model.ProductResponse;
import com.bank.cardordering.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class ProductServiceTest {

    private ProductService productService;

    @BeforeEach
    void setUp() {
        CardProduct product1 = CardProduct.builder()
                .productId("P1").productName("Standard Debit")
                .eligibleAccountTypes(List.of("STANDARD", "PREMIUM"))
                .eligibleBrands(List.of("FIRST_NATIONAL", "METRO_BANK"))
                .active(true).build();

        CardProduct product2 = CardProduct.builder()
                .productId("P2").productName("Premium Credit")
                .eligibleAccountTypes(List.of("PREMIUM"))
                .eligibleBrands(List.of("FIRST_NATIONAL"))
                .active(true).build();

        CardProduct inactiveProduct = CardProduct.builder()
                .productId("P3").productName("Inactive Card")
                .eligibleAccountTypes(List.of("STANDARD", "PREMIUM"))
                .eligibleBrands(List.of("FIRST_NATIONAL"))
                .active(false).build();

        ProductCatalog catalog = new ProductCatalog(Arrays.asList(product1, product2, inactiveProduct));
        productService = new ProductService(catalog);
    }

    @Test
    @DisplayName("Should return both products for PREMIUM + FIRST_NATIONAL")
    void shouldReturnEligibleProductsForPremiumFirstNational() {
        ProductRequest request = new ProductRequest("PREMIUM", "FIRST_NATIONAL");
        ProductResponse response = productService.getEligibleProducts(request);

        assertThat(response.getTotalProducts()).isEqualTo(2);
        assertThat(response.getEligibleProducts()).extracting("productId")
                .containsExactlyInAnyOrder("P1", "P2");
    }

    @Test
    @DisplayName("Should return only product1 for STANDARD + METRO_BANK")
    void shouldReturnOneProductForStandardMetro() {
        ProductRequest request = new ProductRequest("STANDARD", "METRO_BANK");
        ProductResponse response = productService.getEligibleProducts(request);

        assertThat(response.getTotalProducts()).isEqualTo(1);
        assertThat(response.getEligibleProducts().get(0).getProductId()).isEqualTo("P1");
    }

    @Test
    @DisplayName("Should not return inactive products")
    void shouldExcludeInactiveProducts() {
        ProductRequest request = new ProductRequest("STANDARD", "FIRST_NATIONAL");
        ProductResponse response = productService.getEligibleProducts(request);

        assertThat(response.getEligibleProducts())
                .extracting("productId")
                .doesNotContain("P3");
    }

    @Test
    @DisplayName("Should return empty list for unmatched combination")
    void shouldReturnEmptyForUnknownCombination() {
        ProductRequest request = new ProductRequest("STUDENT", "CITY_TRUST");
        ProductResponse response = productService.getEligibleProducts(request);

        assertThat(response.getTotalProducts()).isZero();
        assertThat(response.getEligibleProducts()).isEmpty();
    }

    @Test
    @DisplayName("Should be case-insensitive for account type and brand")
    void shouldBeCaseInsensitive() {
        ProductRequest request = new ProductRequest("premium", "first_national");
        ProductResponse response = productService.getEligibleProducts(request);

        assertThat(response.getTotalProducts()).isEqualTo(2);
    }
}
