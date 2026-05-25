package com.example.bai1_ss8.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class StockRequestDTO {
    @NotBlank(message = "SKU không được để trống")
    private String sku;

    @Positive(message = "Số lượng phải > 0")
    private Integer quantity;
}
