package by.edu.lab;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest(properties="spring.datasource.url=jdbc:h2:mem:lab09test;DB_CLOSE_DELAY=-1")
@AutoConfigureMockMvc class ProductIntegrationTest {
 @Autowired MockMvc mvc;
 @Test void listProducts() throws Exception {mvc.perform(get("/api/products")).andExpect(status().isOk()).andExpect(jsonPath("$[0].sku").value("PEN-001"));}
 @Test void invalidProductReturns400() throws Exception {mvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON).content("{\"sku\":\"x\",\"name\":\"\",\"price\":0,\"quantity\":-1}")).andExpect(status().isBadRequest()).andExpect(jsonPath("$.code").value("VALIDATION_ERROR"));}
 @Test void unknownProductReturns404() throws Exception {mvc.perform(get("/api/products/999999")).andExpect(status().isNotFound()).andExpect(jsonPath("$.code").value("NOT_FOUND"));}
}