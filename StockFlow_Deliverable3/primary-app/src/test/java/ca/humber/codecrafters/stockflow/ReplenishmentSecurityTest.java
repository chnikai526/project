package ca.humber.codecrafters.stockflow;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest @AutoConfigureMockMvc @TestPropertySource(properties="spring.datasource.url=jdbc:h2:mem:d3security;DB_CLOSE_DELAY=-1")
class ReplenishmentSecurityTest {
 @Autowired MockMvc mvc;
 @Test @WithMockUser(roles="VIEWER") void viewerCannotModify() throws Exception {mvc.perform(post("/products").with(csrf())).andExpect(status().isForbidden());mvc.perform(get("/replenishments")).andExpect(status().isForbidden());mvc.perform(post("/replenishments").with(csrf()).param("inventoryId","1")).andExpect(status().isForbidden());}
}
