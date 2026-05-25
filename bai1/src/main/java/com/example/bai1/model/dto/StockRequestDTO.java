package com.example.bai1.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class StockRequestDTO {

    @NotBlank(message = "SKU khong duoc de trong")
    private String sku;

    @Positive(message = "Quantity phai lon hon 0")
    private Integer quantity;
}