package com.ecommerce.inventoryservice.controller;

import com.ecommerce.inventoryservice.entity.Product;
import com.ecommerce.inventoryservice.service.InventoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/products")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(inventoryService.getAllProducts());
    }

    @GetMapping("/db-info")
    public ResponseEntity<Map<String, Object>> getDatabaseInfo() throws SQLException {
        return ResponseEntity.ok(inventoryService.getDatabaseInfo());
    }
}
