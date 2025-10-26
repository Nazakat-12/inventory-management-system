package com.example.inventory.controller;

import com.example.inventory.dto.InventoryItemDTO;
import com.example.inventory.dto.StockMovementRequest;
import com.example.inventory.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/inventory")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    // This is the "desktop app" style logic
    @PostMapping("/add")
    public ResponseEntity<InventoryItemDTO> addStock(@Valid @RequestBody StockMovementRequest request) {
        return ResponseEntity.ok(inventoryService.addStock(request));
    }

    // This is the "desktop app" style logic
    @PostMapping("/remove")
    public ResponseEntity<InventoryItemDTO> removeStock(@Valid @RequestBody StockMovementRequest request) {
        return ResponseEntity.ok(inventoryService.removeStock(request));
    }

    @GetMapping
    public ResponseEntity<InventoryItemDTO> getStock(
            @RequestParam Long productId,
            @RequestParam Long warehouseId) {
        return ResponseEntity.ok(inventoryService.getStockLevel(productId, warehouseId));
    }

    @GetMapping("/warehouse/{warehouseId}")
    public ResponseEntity<List<InventoryItemDTO>> getWarehouseInventory(@PathVariable Long warehouseId) {
        return ResponseEntity.ok(inventoryService.getInventoryByWarehouse(warehouseId));
    }
}

