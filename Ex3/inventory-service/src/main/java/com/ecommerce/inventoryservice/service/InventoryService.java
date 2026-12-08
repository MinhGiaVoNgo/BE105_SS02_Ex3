package com.ecommerce.inventoryservice.service;

import com.ecommerce.inventoryservice.entity.Product;
import com.ecommerce.inventoryservice.repository.ProductRepository;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class InventoryService {

    private final ProductRepository productRepository;
    private final DataSource dataSource;

    public InventoryService(ProductRepository productRepository, DataSource dataSource) {
        this.productRepository = productRepository;
        this.dataSource = dataSource;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Map<String, Object> getDatabaseInfo() throws SQLException {
        try (Connection connection = dataSource.getConnection()) {
            Map<String, Object> info = new LinkedHashMap<>();
            info.put("service", "inventory-service");
            info.put("databaseProduct", connection.getMetaData().getDatabaseProductName());
            info.put("catalog", connection.getCatalog());
            info.put("jdbcUrl", connection.getMetaData().getURL());
            info.put("dataSourceIdentityHash", System.identityHashCode(dataSource));
            return info;
        }
    }
}
