# thuc-hanh

Tổng hợp logging production: console màu dev, JSON rolling async prod, MDC xuyên suốt request.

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
Chạy dev để thấy console màu và traceId. Chạy prod để thấy logs/app.json, JSON metadata, traceId và stack_trace. Async queue có thể block khi đầy; shutdown sạch giúp flush, không bảo đảm khi crash.

