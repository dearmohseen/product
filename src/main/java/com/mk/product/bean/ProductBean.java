package com.mk.product.bean;

import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
public class ProductBean {
    private Long id;
    private String sku;
    private String name;
    private String description;
    private BigDecimal price;
    private String currencyCode = "USD";
    private Integer weightGrams;
    private boolean active = true;
    private Instant createdAtUtc;
    private Instant updatedAtUtc;
}

