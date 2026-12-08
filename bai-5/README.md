# bai-5

Interceptor tạo UUID, đưa vào MDC traceId, đăng ký WebMvcConfigurer và dọn MDC sau request.

## Chạy
Java 17, Maven 3.9+.

```sh
mvn test
mvn spring-boot:run -Dspring-boot.run.profiles=prod
```

Terminal khác:

```sh
curl -i http://localhost:8080/hello
curl -i http://localhost:8080/test-log
```

/test-log cố tình trả HTTP 500. Để chạy dev, thay prod bằng dev. Dừng project trước khi chạy project khác (cùng port 8080).

## Kiểm chứng
Gọi /hello và /test-log, lấy X-Trace-Id từ response và đối chiếu log Controller/Service/Repository; mỗi request khác ID. MDC chỉ truyền trong cùng thread; async cần cơ chế truyền context riêng.

