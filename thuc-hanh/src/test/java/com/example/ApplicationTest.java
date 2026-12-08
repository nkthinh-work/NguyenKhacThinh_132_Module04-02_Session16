package com.example;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.slf4j.MDC;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
@AutoConfigureMockMvc
class ApplicationTest {
    @Autowired MockMvc mvc;
    @Test void endpoints() throws Exception {
        mvc.perform(get("/hello")).andExpect(status().isOk());
        mvc.perform(get("/test-log")).andExpect(status().isInternalServerError());
    }
    @Test void traceIdsAreUniqueAndCleaned() throws Exception {
        String a = mvc.perform(get("/hello")).andReturn().getResponse().getHeader("X-Trace-Id");
        String b = mvc.perform(get("/test-log")).andReturn().getResponse().getHeader("X-Trace-Id");
        assertNotNull(a); assertNotNull(b); assertNotEquals(a,b);
        java.util.UUID.fromString(a); java.util.UUID.fromString(b);
        assertNull(MDC.get("traceId"));
    }
}

