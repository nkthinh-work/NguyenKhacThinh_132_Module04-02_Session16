# bai-1

Tách log level Dev/Prod; root DEBUG ở dev, INFO ở prod; com.example INFO ở prod.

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
Chạy cả dev và prod, gọi /hello: dev có DEBUG, prod không có DEBUG.

