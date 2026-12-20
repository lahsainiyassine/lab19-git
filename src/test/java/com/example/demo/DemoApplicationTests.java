package com.example.demo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest @AutoConfigureMockMvc class DemoApplicationTests { @Autowired MockMvc mvc; @Test void persistenceEndpointsWork() throws Exception { mvc.perform(post("/users").contentType(MediaType.APPLICATION_JSON).content("{\"name\":\"Alice\"}")).andExpect(status().isOk()); mvc.perform(post("/products").contentType(MediaType.APPLICATION_JSON).content("{\"label\":\"Serveur K8s\",\"price\":2500}")).andExpect(status().isOk()); mvc.perform(get("/users")).andExpect(status().isOk()); mvc.perform(get("/products")).andExpect(status().isOk()); } }
