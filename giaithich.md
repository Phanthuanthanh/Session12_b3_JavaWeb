Phần 1 - Phân tích
Đưa các thông số như `hospital.name`, `hospital.hotline` vào `application.properties` mang lại các lợi ích:

- Dễ bảo trì: Đổi tên bệnh viện/hotline chỉ cần sửa 1 nơi, không phải tìm trong nhiều file Java.
- Giảm hard-code: Tách cấu hình ra khỏi logic nghiệp vụ, code gọn và dễ đọc hơn.
- Linh hoạt theo môi trường: Có thể đặt giá trị khác nhau cho dev/test/prod mà không cần sửa code.
- An toàn khi thay đổi: Giảm nguy cơ sửa sót hoặc bỏ sót các vị trí hard-code.
- Dễ vận hành: Người quản trị có thể điều chỉnh thông số cấu hình mà không cần can thiệp sâu vào mã nguồn.
