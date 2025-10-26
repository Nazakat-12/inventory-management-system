package com.example.inventory.repository;

import com.example.inventory.model.InventoryItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InventoryItemRepository extends JpaRepository<InventoryItem, Long> {

    Optional<InventoryItem> findByProductIdAndWarehouseId(Long productId, Long warehouseId);

    List<InventoryItem> findByWarehouseId(Long warehouseId);

    List<InventoryItem> findByProductId(Long productId);

    // This is a great query to show recruiters!
    @Query("SELECT i FROM InventoryItem i WHERE i.product.id = :productId AND i.quantity < :minStockLevel")
    List<InventoryItem> findLowStockItems(Long productId, Integer minStockLevel);
}

