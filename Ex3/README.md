# Bài tập 3: Thiết kế Database riêng biệt (Physical Isolation)

## 1. Khởi tạo 2 database trên PostgreSQL
Chạy file `init-databases.sql` bằng `psql`:
```bash
psql -U postgres -f init-databases.sql
```
Lệnh này tạo 2 database độc lập:
- `user_db` với bảng `users`
- `inventory_db` với bảng `products`

## 2. Chạy độc lập 2 Spring Boot Service
- **user-service** (port `8081`, trỏ tới `jdbc:postgresql://localhost:5432/user_db`, Hikari pool `UserServiceHikariPool`):
  ```bash
  cd user-service
  mvn spring-boot:run
  ```
- **inventory-service** (port `8082`, trỏ tới `jdbc:postgresql://localhost:5432/inventory_db`, Hikari pool `InventoryServiceHikariPool`):
  ```bash
  cd inventory-service
  mvn spring-boot:run
  ```

## 3. Kiểm tra tách biệt kết nối (Physical Isolation)
- Gọi `GET http://localhost:8081/api/v1/users` và `GET http://localhost:8081/api/v1/users/db-info`
- Gọi `GET http://localhost:8082/api/v1/products` và `GET http://localhost:8082/api/v1/products/db-info`

Mỗi service chạy trong JVM riêng, sở hữu `DataSource` / `HikariPool` riêng và kết nối tới database vật lý riêng (`user_db` vs `inventory_db`). Khi một database bảo trì hoặc dừng, service còn lại vẫn hoạt động bình thường.
