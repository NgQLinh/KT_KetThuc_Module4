# Cinema Promotion Management System

Hệ thống quản lý khuyến mãi cho rạp chiếu phim.

## Yêu cầu hệ thống

- Java 17+
- MySQL 8.0+
- Gradle
- Application Server (Tomcat 10+)

## Cài đặt

### 1. Tạo Database

Chạy script SQL trong file `database.sql` (hoặc script bạn đã cung cấp) để tạo database và bảng:

```sql
CREATE DATABASE cinema_promotion_db;
USE cinema_promotion_db;
-- ... (xem script SQL đã cung cấp)
```

### 2. Cấu hình Database Connection

Mở file `src/main/java/com/example/codegym/util/DatabaseConnection.java` và cập nhật thông tin kết nối:

```java
private static final String URL = "jdbc:mysql://localhost:3306/cinema_promotion_db?useSSL=false&serverTimezone=UTC&characterEncoding=UTF-8";
private static final String USERNAME = "root";  // Thay đổi nếu cần
private static final String PASSWORD = "";      // Thay đổi nếu cần
```

### 3. Build và Deploy

```bash
# Build project
./gradlew build

# Hoặc trên Windows
gradlew.bat build

# Deploy file WAR vào Tomcat
# Copy file từ build/libs/codegym-1.0-SNAPSHOT.war vào thư mục webapps của Tomcat
```

## Chức năng

1. **Danh sách khuyến mãi**: Hiển thị tất cả các chương trình khuyến mãi
2. **Thêm khuyến mãi**: Thêm mới chương trình khuyến mãi với validation đầy đủ
3. **Sửa khuyến mãi**: Cập nhật thông tin khuyến mãi
4. **Xóa khuyến mãi**: Xóa với xác nhận popup
5. **Tìm kiếm**: Tìm kiếm theo mức giảm giá, ngày bắt đầu, ngày kết thúc hoặc cả 3 điều kiện

## Validation

- Tất cả các trường đều bắt buộc
- Thời gian bắt đầu phải > thời gian hiện tại
- Thời gian kết thúc phải > thời gian bắt đầu ít nhất 1 ngày
- Mức giảm giá phải > 10.000 VNĐ
- Định dạng ngày: dd/MM/yyyy

## URL Mapping

- `/promotions` - Danh sách khuyến mãi
- `/promotions/form` - Form thêm/sửa (thêm `?id=xxx` để sửa)
- `/promotions/save` - Lưu dữ liệu (POST)
- `/promotions/delete` - Xóa khuyến mãi (POST)
- `/promotions/search` - Tìm kiếm (GET)

