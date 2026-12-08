package com.ecommerce.userservice.service;

import com.ecommerce.userservice.entity.User;
import com.ecommerce.userservice.repository.UserRepository;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final DataSource dataSource;

    public UserService(UserRepository userRepository, DataSource dataSource) {
        this.userRepository = userRepository;
        this.dataSource = dataSource;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Map<String, Object> getDatabaseInfo() throws SQLException {
        try (Connection connection = dataSource.getConnection()) {
            Map<String, Object> info = new LinkedHashMap<>();
            info.put("service", "user-service");
            info.put("databaseProduct", connection.getMetaData().getDatabaseProductName());
            info.put("catalog", connection.getCatalog());
            info.put("jdbcUrl", connection.getMetaData().getURL());
            info.put("dataSourceIdentityHash", System.identityHashCode(dataSource));
            return info;
        }
    }
}
