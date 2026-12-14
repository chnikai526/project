package ca.humber.codecrafters.stockflow;
import ca.humber.codecrafters.stockflow.model.Role;
import ca.humber.codecrafters.stockflow.repository.AppUserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest @AutoConfigureMockMvc
@TestPropertySource(properties={"spring.datasource.url=jdbc:h2:mem:securitytests;DB_CLOSE_DELAY=-1"})
class SecurityIntegrationTest {
 @Autowired MockMvc mvc;@Autowired AppUserRepository users;@Autowired PasswordEncoder encoder;
 @Test void registrationHashesPasswordAndPreventsRoleEscalation() throws Exception {
  String email="demo-"+UUID.randomUUID()+"@example.com";
  mvc.perform(post("/register").with(csrf()).param("fullName","Sample Viewer").param("email",email).param("password","TestingPass123!").param("confirmPassword","TestingPass123!").param("role","ADMIN"))
   .andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/login"));
  var user=users.findByEmailIgnoreCase(email).orElseThrow();assertEquals(Role.VIEWER,user.getRole());
  assertNotEquals("TestingPass123!",user.getPasswordHash());assertTrue(encoder.matches("TestingPass123!",user.getPasswordHash()));
 }
 @Test void unauthenticatedCannotCreate() throws Exception {mvc.perform(get("/products/new")).andExpect(status().is3xxRedirection());}
 @Test @WithMockUser(roles="VIEWER") void viewerCannotCreateOrAccessAdmin() throws Exception {
  mvc.perform(get("/products/new")).andExpect(status().isForbidden());mvc.perform(get("/admin")).andExpect(status().isForbidden());
 }
 @Test @WithMockUser(roles="STAFF") void staffCanCreateButNotAdmin() throws Exception {
  mvc.perform(get("/products/new")).andExpect(status().isOk());mvc.perform(get("/admin")).andExpect(status().isForbidden());
 }
 @Test @WithMockUser(roles="ADMIN") void adminCanSeeEditPage() throws Exception {
  mvc.perform(get("/admin")).andExpect(status().isOk());mvc.perform(get("/admin/products/1/edit")).andExpect(status().isOk());
 }
 @Test void anonymousCanSeePublicPages() throws Exception {
  mvc.perform(get("/")).andExpect(status().isOk());mvc.perform(get("/about")).andExpect(status().isOk());
  mvc.perform(get("/register")).andExpect(status().isOk());mvc.perform(get("/login")).andExpect(status().isOk());
 }
 @Test @WithMockUser(roles="STAFF") void staffCannotDelete() throws Exception {
  mvc.perform(post("/admin/products/1/delete").with(csrf())).andExpect(status().isForbidden());
 }
}
