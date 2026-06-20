package com.example.qlpt.dto.auth;


public class UserResponse {
    private Long id;
    private String email;
    private String fullName;
    private String phoneNumber;

    public UserResponse(Long id, String email, String fullName, String phoneNumber) {
        this.id = id;
        this.email = email;
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
    }
    public Long getId() {return id;}
    public String getEmail() {return email;}
    public String getFullName() {return fullName;}
    public String getPhoneNumber() {return phoneNumber;}
}
