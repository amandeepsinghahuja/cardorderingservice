package com.bank.cardordering;

import com.bank.cardordering.model.ProductRequest;
import com.bank.cardordering.model.ProductResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class CardProductControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("POST /api/v1/card-products/eligible - returns products for valid request")
    void shouldReturnEligibleProducts() throws Exception {
        ProductRequest request = new ProductRequest("PREMIUM", "FIRST_NATIONAL");

        MvcResult result = mockMvc.perform(post("/api/v1/card-products/eligible")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.accountType").value("PREMIUM"))
                .andExpect(jsonPath("$.bankBrand").value("FIRST_NATIONAL"))
                .andExpect(jsonPath("$.totalProducts").isNumber())
                .andExpect(jsonPath("$.eligibleProducts").isArray())
                .andReturn();

        ProductResponse response = objectMapper.readValue(
                result.getResponse().getContentAsString(), ProductResponse.class);
        assertThat(response.getEligibleProducts()).isNotEmpty();
    }

    @Test
    @DisplayName("POST /api/v1/card-products/eligible - returns 400 when accountType is blank")
    void shouldReturn400WhenAccountTypeBlank() throws Exception {
        ProductRequest request = new ProductRequest("", "FIRST_NATIONAL");

        mockMvc.perform(post("/api/v1/card-products/eligible")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }

    @Test
    @DisplayName("POST /api/v1/card-products/eligible - returns 400 when bankBrand is blank")
    void shouldReturn400WhenBankBrandBlank() throws Exception {
        ProductRequest request = new ProductRequest("STANDARD", "");

        mockMvc.perform(post("/api/v1/card-products/eligible")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }

    @Test
    @DisplayName("POST /api/v1/card-products/eligible - returns empty list for unknown combination")
    void shouldReturnEmptyForUnknownCombination() throws Exception {
        ProductRequest request = new ProductRequest("UNKNOWN_TYPE", "UNKNOWN_BRAND");

        mockMvc.perform(post("/api/v1/card-products/eligible")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalProducts").value(0))
                .andExpect(jsonPath("$.eligibleProducts").isEmpty());
    }
}
