package ca.humber.codecrafters.stockflow.web;
import ca.humber.codecrafters.stockflow.repository.AppUserRepository;
import ca.humber.codecrafters.stockflow.service.UserAccountService;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller
public class AuthController {
 private final UserAccountService accounts;private final AppUserRepository users;
 public AuthController(UserAccountService accounts,AppUserRepository users){this.accounts=accounts;this.users=users;}
 @GetMapping("/login") String login(Model model){model.addAttribute("activePage","login");return "auth/login";}
 @GetMapping("/register") String registerForm(Model model){model.addAttribute("registrationForm",new RegistrationForm());model.addAttribute("activePage","register");return "auth/register";}
 @PostMapping("/register") String register(@Valid @ModelAttribute("registrationForm") RegistrationForm form,BindingResult errors,Model model,RedirectAttributes redirect){
  if(form.getPassword()!=null&&!form.getPassword().equals(form.getConfirmPassword()))errors.rejectValue("confirmPassword","mismatch","Passwords do not match.");
  if(form.getEmail()!=null&&users.existsByEmailIgnoreCase(form.getEmail().trim()))errors.rejectValue("email","duplicate","An account with this email already exists.");
  if(errors.hasErrors()){model.addAttribute("activePage","register");return "auth/register";}
  try{accounts.register(form);redirect.addFlashAttribute("registered","Account created. Sign in using your email and password.");return "redirect:/login";}
  catch(DataIntegrityViolationException | IllegalArgumentException e){errors.rejectValue("email","duplicate","This email is already registered.");model.addAttribute("activePage","register");return "auth/register";}
 }
}
