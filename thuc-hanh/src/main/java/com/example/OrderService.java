package com.example;
import org.slf4j.*;
import org.springframework.stereotype.Service;
@Service
public class OrderService {
    private static final Logger log = LoggerFactory.getLogger(OrderService.class);
    private final OrderRepository repository;
    public OrderService(OrderRepository repository) { this.repository = repository; }
    public void process() { log.info("Service: processing order"); repository.find(); }
}

