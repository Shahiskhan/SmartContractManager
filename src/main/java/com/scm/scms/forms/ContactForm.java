package com.scm.scms.forms;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class ContactForm {

    @NotBlank(message = "name is required")
private String name;

@NotBlank(message = "email is required")
@Email(message = "invalid email")
private String email;

@NotBlank(message = "phone number is required")
@Pattern(regexp = "^[0-9]{11}$",message = "invalid number")
private String phoneNumber;

@NotBlank(message = "address is required")
private String address;

private String description;

private String websiteLink;

private String linkedInLink;

private boolean favurite;


private MultipartFile contactimage;

}
