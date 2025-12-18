package com.scm.scms.forms;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class UserForm {
    
   @NotBlank(message = "Username is required")
  // @Size(min = 3 ,message = "Min 3 character is required")
    private String name;

     @Email(message="invalid email")
   @NotBlank(message="Email is required")
    private String email;

      @NotBlank(message = " password is requiresd")
    // @Size(min=6, message = "minimum 6 character")
    private String password;
    
    @NotBlank(message = "Phone number is required")
   // @Size(min=10,max=11,message = "Minimum 10 character phone number ")
    private String phoneNumber;


    @NotBlank(message = "about is neccosory ")
    private String about;
    
}
