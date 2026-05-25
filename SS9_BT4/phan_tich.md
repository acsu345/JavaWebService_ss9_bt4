# Phân tích cấu hình Log cho môi trường Dev và Prod

Việc cấu hình log khác nhau giữa môi trường Phát triển (Dev) và Sản xuất (Prod) là rất quan trọng để đảm bảo hiệu suất và khả năng quản trị.

### 1. Môi trường Dev (Development)
- **Mục tiêu:** Giúp lập trình viên theo dõi luồng chạy của code và tìm lỗi nhanh nhất.
- **Hình thức:** In ra màn hình **Console** (màn hình đen chạy chữ trong IDE).
- **Mức độ (Level):** **DEBUG**. Ở mức này, log sẽ hiển thị rất chi tiết từng bước hoạt động của ứng dụng.
- **Đặc điểm:** Không cần lưu file vì dev thường xem trực tiếp khi đang chạy code.

### 2. Môi trường Prod (Production)
- **Mục tiêu:** Theo dõi hoạt động của hệ thống ổn định, tiết kiệm tài nguyên và phục vụ việc tra cứu lỗi cũ.
- **Hình thức:** Lưu ra **File** (ví dụ: `app.log`).
- **Mức độ (Level):** **INFO**. Chỉ ghi lại các sự kiện quan trọng để tránh làm file log quá lớn.
- **Cơ chế tự động:**
    - **Cắt file (Rolling):** Khi file đạt 10MB sẽ tạo file mới để dễ mở và quản lý.
    - **Nén & Lưu trữ:** Giữ tối đa 30 ngày để không làm đầy ổ cứng Server.
- **Cách thực hiện:** Sử dụng các thuộc tính `logging.*` trực tiếp trong file `application.properties` của Spring Boot (không dùng file XML rời).

### Tóm tắt sự khác biệt
| Đặc điểm | Dev (Phát triển) | Prod (Sản xuất) |
| :--- | :--- | :--- |
| **Nơi hiển thị** | Console (Màn hình) | File (Lưu ổ cứng) |
| **Độ chi tiết** | Cao (DEBUG) | Vừa đủ (INFO) |
| **Tiết kiệm ổ cứng** | Không quan trọng | Rất quan trọng (Cắt/Nén file) |
