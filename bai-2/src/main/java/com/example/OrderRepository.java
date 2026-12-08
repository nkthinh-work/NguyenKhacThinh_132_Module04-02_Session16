package com.example;
import org.slf4j.*;
import org.springframework.stereotype.Repository;
@Repository
public class OrderRepository {
    private static final Logger log = LoggerFactory.getLogger(OrderRepository.class);
    public void find() { log.info("Repository: lookup demo order"); }
}

