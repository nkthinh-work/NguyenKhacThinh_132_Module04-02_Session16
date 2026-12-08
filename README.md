# Spring Boot Logging

7 project Maven độc lập, mỗi project có README và test.

- [Bài 1](bai-1/README.md): Tách log level Dev/Prod; root DEBUG ở dev, INFO ở prod; com.example INFO ở prod.
- [Bài 2](bai-2/README.md): RollingFileAppender theo ngày và dung lượng 10MB, giữ 30 ngày, thêm giới hạn tổng 2GB.
- [Bài 3](bai-3/README.md): LogstashEncoder xuất mỗi event một JSON line; stack_trace chứa exception.
- [Bài 4](bai-4/README.md): Thêm app_name=order-service và env=production vào mọi JSON event.
- [Bài 5](bai-5/README.md): Interceptor tạo UUID, đưa vào MDC traceId, đăng ký WebMvcConfigurer và dọn MDC sau request.
- [Bài 6](bai-6/README.md): AsyncAppender bọc FILE, queueSize=512, discardingThreshold=0.
- [Thực hành](thuc-hanh/README.md): Tổng hợp logging production: console màu dev, JSON rolling async prod, MDC xuyên suốt request.

Chạy từ thư mục bài tương ứng bằng mvn spring-boot:run. Project thực hành mặc định prod. Log không được commit lên Git.

Kiểm thử runtime cần Java/Maven và tải dependency.
