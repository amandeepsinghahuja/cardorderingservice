package com.bank.cardordering.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CardProduct {

    private String productId;
    private String productName;
    private String productCode;
    private String cardType;          // DEBIT, CREDIT, PREPAID
    private String networkScheme;     // VISA, MASTERCARD, AMEX
    private String tier;              // STANDARD, GOLD, PLATINUM, BLACK
    private List<String> eligibleAccountTypes;
    private List<String> eligibleBrands;
    private String description;
    private String annualFee;
    private String creditLimit;
    private List<String> features;
    private boolean active;
}
