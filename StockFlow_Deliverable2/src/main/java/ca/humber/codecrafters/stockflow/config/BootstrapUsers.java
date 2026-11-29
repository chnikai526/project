package ca.humber.codecrafters.stockflow.config;
import ca.humber.codecrafters.stockflow.model.*;
import ca.humber.codecrafters.stockflow.repository.AppUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.Locale;
@Configuration
public class BootstrapUsers {
 @Bean CommandLineRunner optionalPrivilegedUsers(AppUserRepository users,PasswordEncoder encoder,Environment env){
  return args->{seed(users,encoder,env,"STOCKFLOW_ADMIN_EMAIL","STOCKFLOW_ADMIN_PASSWORD",Role.ADMIN);
                seed(users,encoder,env,"STOCKFLOW_STAFF_EMAIL","STOCKFLOW_STAFF_PASSWORD",Role.STAFF);};
 }
 private void seed(AppUserRepository users,PasswordEncoder encoder,Environment env,String emailVar,String passVar,Role role){
  String email=env.getProperty(emailVar,"" ).trim().toLowerCase(Locale.ROOT);
  String pass=env.getProperty(passVar,"" );
  if(email.isBlank()&&pass.isBlank())return;
  if(email.isBlank()||pass.length()<12)throw new IllegalStateException("Set "+emailVar+" and a 12+ character "+passVar+" together.");
  if(users.existsByEmailIgnoreCase(email))return;
  AppUser user=new AppUser();user.setFullName(role==Role.ADMIN?"StockFlow Administrator":"StockFlow Staff");
  user.setEmail(email);user.setRole(role);user.setPasswordHash(encoder.encode(pass));users.save(user);
 }
}
