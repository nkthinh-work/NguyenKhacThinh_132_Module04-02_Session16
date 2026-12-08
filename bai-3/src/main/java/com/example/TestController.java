package com.example;
import org.slf4j.*;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController
public class TestController {
    private static final Logger log = LoggerFactory.getLogger(TestController.class);
    private final OrderService service;
    public TestController(OrderService service) { this.service = service; }
    @GetMapping("/hello")
    public Map<String,String> hello() {
        log.debug("DEBUG: incoming hello");
        log.info("Controller: hello");
        service.process();
        return Map.of("message","hello");
    }
    @GetMapping("/test-log")
    public void testLog() {
        log.info("Controller: start test");
        log.warn("Simulated warning");
        service.process();
        throw new IllegalStateException("Intentional test exception");
    }
}

