package com.pharmacy.inventory.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Builder
@AllArgsConstructor
public class MedicineDTO {
    private Long id;
    private String name;
    private String categoryName;
    private Integer quantity;
    private BigDecimal price;
    private LocalDate expiryDate;
}
