package com.bank.cardordering.config;

import com.bank.cardordering.model.ProductCatalog;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;

import java.io.IOException;

@Slf4j
@Configuration
public class ProductDataConfig {

    @Value("${app.products.data-file:classpath:data/products.json}")
    private Resource productsDataFile;

    @Bean
    public ProductCatalog productCatalog(ObjectMapper objectMapper) throws IOException {
        log.info("Loading product catalog from: {}", productsDataFile.getDescription());
        ProductCatalog catalog = objectMapper.readValue(
                productsDataFile.getInputStream(),
                ProductCatalog.class
        );
        log.info("Loaded {} products into catalog", catalog.getProducts().size());
        return catalog;
    }
}
