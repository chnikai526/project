package ca.humber.codecrafters.stockflow.config;
import ca.humber.codecrafters.stockflow.service.UserAccountService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
public class SecurityConfig {
 @Bean PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
 @Bean SecurityFilterChain securityFilterChain(HttpSecurity http,UserAccountService accounts) throws Exception {
  return http
   .authorizeHttpRequests(a->a
    .requestMatchers(org.springframework.http.HttpMethod.POST,"/products").hasAnyRole("ADMIN","STAFF")
    .requestMatchers("/replenishments/**").hasAnyRole("ADMIN","STAFF")
    .requestMatchers("/admin/**").hasRole("ADMIN")
    .requestMatchers("/products/new").hasAnyRole("ADMIN","STAFF")
    .requestMatchers("/","/about","/products","/products/*","/warehouses","/login","/register","/css/**","/js/**","/images/**","/error").permitAll()
    .anyRequest().authenticated())
   .formLogin(f->f.loginPage("/login").loginProcessingUrl("/login").usernameParameter("email").defaultSuccessUrl("/",false).failureUrl("/login?error").permitAll())
   .logout(l->l.logoutUrl("/logout").logoutSuccessUrl("/login?logout").permitAll())
   .userDetailsService(accounts)
   .build();
 }
}
