package com.example.demo.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
public class EmployeeRequest {
@NotBlank(message = "First name is mandatory") //adding data validations
@Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
private String firstName;
@NotBlank(message = "Last name is mandatory") //adding data validations
@Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
private String lastname;
@NotBlank(message = "Email is mandatory")//adding data validations
@Email(message = "please provide a valid email address")
private String email;
public EmployeeRequest(String firstName, String lastname, String email) {
super();
this.firstName = firstName;
this.lastname = lastname;
this.email = email;
}
public String getFirstName() {
return firstName;
}
public void setFirstName(String firstName) {
this.firstName = firstName;
}
public String getLastname() {
return lastname;
}
public void setLastname(String lastname) {
this.lastname = lastname;
}
public String getEmail() {
return email;
}
public void setEmail(String email) {
this.email = email;
}
}
