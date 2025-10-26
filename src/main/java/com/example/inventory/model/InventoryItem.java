package com.example.inventory.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * This is the "join table" that represents the core of the system.
 * It tracks HOW MANY of a specific PRODUCT exists in a specific WAREHOUSE.
 */
@Entity
@Data
@NoArgsConstructor
@Table(name = "inventory_items", uniqueConstraints = {
        // A product can only have one entry per warehouse
        @UniqueConstraint(columnNames = {"product_id", "warehouse_id"})
})
public class InventoryItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id")
    private Product product;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "warehouse_id")
    private Warehouse warehouse;

    @Column(nullable = false)
    private Integer quantity;
}

