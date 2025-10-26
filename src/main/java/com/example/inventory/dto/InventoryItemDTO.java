package com.example.inventory.dto;

// DTO for returning stock levels
public record InventoryItemDTO(
        Long id,
        Long productId,
        String productName,
        String productSku,
        Long warehouseId,
        String warehouseName,
        Integer quantity
) {}

