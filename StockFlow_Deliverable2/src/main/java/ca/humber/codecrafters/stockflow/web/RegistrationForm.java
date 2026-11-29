package ca.humber.codecrafters.stockflow.web;
import jakarta.validation.constraints.*;
public class RegistrationForm {
 @NotBlank(message="Full name is required.") @Size(min=2,max=80,message="Name must be 2–80 characters.") private String fullName;
 @NotBlank(message="Email is required.") @Email(message="Enter a valid email address.") @Size(max=160) private String email;
 @NotBlank(message="Password is required.") @Size(min=8,max=72,message="Password must be 8–72 characters.") private String password;
 @NotBlank(message="Please confirm your password.") private String confirmPassword;
 public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getPassword(){return password;} public void setPassword(String v){password=v;}
 public String getConfirmPassword(){return confirmPassword;} public void setConfirmPassword(String v){confirmPassword=v;}
}
