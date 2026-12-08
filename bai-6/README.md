# bai-6

AsyncAppender bọc FILE, queueSize=512, discardingThreshold=0.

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
Kiểm tra logs/app.log. Khi queue đầy, neverBlock=false có thể chặn để tránh bỏ log; không cam kết TPS hoặc không mất log khi crash. So sánh tải trước/sau trên cùng máy.

