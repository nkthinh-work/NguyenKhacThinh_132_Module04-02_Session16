# bai-2

RollingFileAppender theo ngày và dung lượng 10MB, giữ 30 ngày, thêm giới hạn tổng 2GB.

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
Kiểm tra logs/app.log; tạo nhiều lượt request hoặc tạm giảm maxFileSize để kiểm tra rollover, rồi khôi phục 10MB.

