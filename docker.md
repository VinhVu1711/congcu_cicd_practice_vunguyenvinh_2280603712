# Hướng dẫn Docker cho dự án Spring Boot

Dự án này sử dụng Docker để đóng gói và Docker Compose để quản lý các dịch vụ (Ứng dụng và MySQL).

## 1. Dockerfile
`Dockerfile` được cấu hình để:
- Sử dụng Maven 3.9.11 và JDK 21 để build ứng dụng (Giai đoạn build).
- Sử dụng JRE 21 để chạy ứng dụng (Giai đoạn chạy) giúp giảm kích thước image.
- Expose port 8080.

## 2. Docker Compose
Tệp `docker-compose.yml` định nghĩa 2 dịch vụ:
- **db**: Sử dụng MySQL 8.0 image.
- **app**: Build từ `Dockerfile` hiện tại.

### Các lệnh cơ bản:
- **Khởi động các dịch vụ:**
  ```bash
  docker-compose up -d
  ```
- **Dừng các dịch vụ:**
  ```bash
  docker-compose down
  ```
- **Xây dựng lại app sau khi thay đổi code:**
  ```bash
  docker-compose up -d --build
  ```
- **Xem log của ứng dụng:**
  ```bash
  docker-compose logs -f app
  ```

## 3. Cấu hình kết nối Database
Ứng dụng được cấu hình để kết nối với container `db` thông qua biến môi trường:
- `SPRING_DATASOURCE_URL`: `jdbc:mysql://db:3306/vunguyenvinh_2280603712`
- `SPRING_DATASOURCE_USERNAME`: `root`
- `SPRING_DATASOURCE_PASSWORD`: `root`