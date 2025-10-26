package com.example.inventory.service;

import com.example.inventory.dto.InventoryItemDTO;
import com.example.inventory.dto.StockMovementRequest;
import com.example.inventory.exception.InsufficientStockException;
import com.example.inventory.exception.ResourceNotFoundException;
import com.example.inventory.model.InventoryItem;
import com.example.inventory.model.Product;
import com.example.inventory.model.Warehouse;
import com.example.inventory.repository.InventoryItemRepository;
import com.example.inventory.repository.ProductRepository;
import com.example.inventory.repository.WarehouseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // <-- Very Important!

import java.util.List;
import java.util.stream.Collectors;

@Service
public class InventoryService {

    @Autowired
    private InventoryItemRepository inventoryItemRepository;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private WarehouseRepository warehouseRepository;

    /**
     * Adds stock for a product in a specific warehouse.
     * This method is @Transactional, meaning if any part fails, the entire operation is rolled back.
     * This is a core concept for backend roles.
     */
    @Transactional
    public InventoryItemDTO addStock(StockMovementRequest request) {
        Product product = productRepository.findById(request.productId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + request.productId()));

        Warehouse warehouse = warehouseRepository.findById(request.warehouseId())
                .orElseThrow(() -> new ResourceNotFoundException("Warehouse not found with id: " + request.warehouseId()));

        // Find if this item already exists in this warehouse
        InventoryItem item = inventoryItemRepository.findByProductIdAndWarehouseId(product.getId(), warehouse.getId())
                .orElseGet(() -> {
                    // If not, create a new inventory item
                    InventoryItem newItem = new InventoryItem();
                    newItem.setProduct(product);
                    newItem.setWarehouse(warehouse);
                    newItem.setQuantity(0);
                    return newItem;
                });

        // Add the new quantity
        item.setQuantity(item.getQuantity() + request.quantity());
        InventoryItem savedItem = inventoryItemRepository.save(item);
        return convertToDTO(savedItem);
    }

    /**
     * Removes stock for a product from a specific warehouse.
     */
    @Transactional
    public InventoryItemDTO removeStock(StockMovementRequest request) {
        InventoryItem item = inventoryItemRepository.findByProductIdAndWarehouseId(request.productId(), request.warehouseId())
                .orElseThrow(() -> new ResourceNotFoundException("No stock found for product " + request.productId() + " in warehouse " + request.warehouseId()));

        int currentQuantity = item.getQuantity();
        int quantityToRemove = request.quantity();

        if (currentQuantity < quantityToRemove) {
            throw new InsufficientStockException("Not enough stock. Current quantity: " + currentQuantity + ", Requested: " + quantityToRemove);
        }

        item.setQuantity(currentQuantity - quantityToRemove);
        InventoryItem savedItem = inventoryItemRepository.save(item);
        return convertToDTO(savedItem);
    }

    /**
     * Gets the stock level for a specific product in a specific warehouse.
     */
    public InventoryItemDTO getStockLevel(Long productId, Long warehouseId) {
        InventoryItem item = inventoryItemRepository.findByProductIdAndWarehouseId(productId, warehouseId)
                .orElseThrow(() -> new ResourceNotFoundException("No stock found for product " + productId + " in warehouse " + warehouseId));
        return convertToDTO(item);
    }

    /**
     * Gets all inventory for a specific warehouse.
     */
    public List<InventoryItemDTO> getInventoryByWarehouse(Long warehouseId) {
        return inventoryItemRepository.findByWarehouseId(warehouseId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // --- Helper Method ---
    private InventoryItemDTO convertToDTO(InventoryItem item) {
        return new InventoryItemDTO(
                item.getId(),
                item.getProduct().getId(),
                item.getProduct().getName(),
                item.getProduct().getSku(),
                item.getWarehouse().getId(),
                item.getWarehouse().getName(),
                item.getQuantity()
        );
    }
}

