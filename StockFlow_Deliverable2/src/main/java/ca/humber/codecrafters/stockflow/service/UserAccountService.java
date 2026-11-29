package ca.humber.codecrafters.stockflow.service;
import ca.humber.codecrafters.stockflow.model.*;
import ca.humber.codecrafters.stockflow.repository.AppUserRepository;
import ca.humber.codecrafters.stockflow.web.RegistrationForm;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Locale;
@Service
public class UserAccountService implements UserDetailsService {
 private final AppUserRepository users; private final PasswordEncoder encoder;
 public UserAccountService(AppUserRepository users,PasswordEncoder encoder){this.users=users;this.encoder=encoder;}
 @Override @Transactional(readOnly=true) public UserDetails loadUserByUsername(String email){return users.findByEmailIgnoreCase(email.trim()).orElseThrow(()->new UsernameNotFoundException("Account not found"));}
 @Transactional public AppUser register(RegistrationForm form){
  String email=form.getEmail().trim().toLowerCase(Locale.ROOT);
  if(users.existsByEmailIgnoreCase(email)) throw new IllegalArgumentException("An account with this email already exists.");
  AppUser user=new AppUser();user.setFullName(form.getFullName().trim());user.setEmail(email);
  user.setPasswordHash(encoder.encode(form.getPassword()));user.setRole(Role.VIEWER);
  return users.save(user);
 }
}
