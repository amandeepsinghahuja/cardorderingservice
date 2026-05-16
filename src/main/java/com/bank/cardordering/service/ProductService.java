package com.bank.cardordering.service;

import com.bank.cardordering.model.CardProduct;
import com.bank.cardordering.model.ProductCatalog;
import com.bank.cardordering.model.ProductRequest;
import com.bank.cardordering.model.ProductResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductCatalog productCatalog;

    /**
     * Retrieves eligible card products for the given account type and bank brand.
     *
     * Business rules:
     * 1. Product must be active.
     * 2. Product's eligibleAccountTypes must contain the requested accountType (case-insensitive).
     * 3. Product's eligibleBrands must contain the requested bankBrand (case-insensitive).
     *
     * @param request containing accountType and bankBrand
     * @return ProductResponse with list of matching products
     */
    public ProductResponse getEligibleProducts(ProductRequest request) {
        String accountType = request.getAccountType().toUpperCase();
        String bankBrand   = request.getBankBrand().toUpperCase();

        log.info("Fetching eligible products for accountType={} bankBrand={}", accountType, bankBrand);

        List<CardProduct> eligible = productCatalog.getProducts().stream()
                .filter(CardProduct::isActive)
                .filter(p -> containsIgnoreCase(p.getEligibleAccountTypes(), accountType))
                .filter(p -> containsIgnoreCase(p.getEligibleBrands(), bankBrand))
                .toList();

        log.info("Found {} eligible products", eligible.size());

        return ProductResponse.builder()
                .accountType(accountType)
                .bankBrand(bankBrand)
                .totalProducts(eligible.size())
                .eligibleProducts(eligible)
                .build();
    }

    private boolean containsIgnoreCase(List<String> list, String value) {
        if (list == null) return false;
        return list.stream().anyMatch(item -> item.equalsIgnoreCase(value));
    }
}
