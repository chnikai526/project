package ca.humber.codecrafters.stockflow;
import ca.humber.codecrafters.stockflow.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.security.test.context.support.WithMockUser;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.context.TestPropertySource;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest @AutoConfigureMockMvc
@TestPropertySource(properties={"spring.datasource.url=jdbc:h2:mem:stockflowtest;DB_CLOSE_DELAY=-1"})
class StockFlowIntegrationTest {
 @Autowired MockMvc mvc;
 @Autowired ProductRepository products;
 @Test void listIsPopulatedAndFilterable() throws Exception {
  assertTrue(products.count()>=10);
  mvc.perform(get("/products").param("categoryId","1").param("brandId","1").param("sort","price").param("direction","desc"))
   .andExpect(status().isOk()).andExpect(view().name("products/list")).andExpect(content().string(containsString("MX Master Wireless Mouse")));
 }
 @Test @WithMockUser(roles="ADMIN") void invalidProductShowsErrors() throws Exception {
  mvc.perform(post("/products").with(csrf()).param("name","").param("sku","bad!").param("price","-3").param("categoryId","99999").param("brandId","1").param("supplierId","1"))
   .andExpect(status().isOk()).andExpect(view().name("products/new")).andExpect(content().string(containsString("Product name is required")));
 }
 @Test @WithMockUser(roles="ADMIN") void createProductAndViewIt() throws Exception {
  mvc.perform(post("/products").with(csrf()).param("name","Test Inventory Item").param("sku","TEST-ITEM-9001").param("price","12.99").param("categoryId","1").param("brandId","1").param("supplierId","1"))
   .andExpect(status().is3xxRedirection()).andExpect(redirectedUrlPattern("/products/*"));
  assertTrue(products.existsBySkuIgnoreCase("TEST-ITEM-9001"));
 }
 @Test @WithMockUser(roles="ADMIN") void duplicateSkuIsRejected() throws Exception {
  mvc.perform(post("/products").with(csrf()).param("name","Different Mouse").param("sku","ELEC-MX01").param("price","12.99").param("categoryId","1").param("brandId","1").param("supplierId","1"))
   .andExpect(status().isOk()).andExpect(view().name("products/new")).andExpect(content().string(containsString("This SKU already exists")));
 }
}
