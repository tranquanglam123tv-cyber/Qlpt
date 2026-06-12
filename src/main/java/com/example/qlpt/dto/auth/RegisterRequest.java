package com.example.qlpt.dto.auth;

public class RegisterRequest {

    private String email;
    private String password;
    private String fullName;
    private String phoneNumber;

    //get
    public String getFullName() {return fullName;}

    public String getEmail() {return email;}

    public String getPassword() {return password;}

    public String getPhoneNumber() {return phoneNumber;}

    //set

    public void setFullName(String fullName) {this.fullName = fullName;}

    public void setEmail(String email) { this.email = email;}

    public void setPhoneNumber(String phoneNumber) {this.phoneNumber = phoneNumber;}

    public void setPassword(String password) {this.password = password;}
}
