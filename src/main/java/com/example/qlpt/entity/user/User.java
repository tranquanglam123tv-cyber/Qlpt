package com.example.qlpt.entity.user;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 150)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(name = "full_name")
    private String fullName;

    private String phoneNumber;

    public User() {}

    public User(String email, String password, String fullName, String phoneNumber) {
        this.email = email;
        this.fullName = fullName;
        this.password = password;
        this.phoneNumber = phoneNumber;
    }
    //get
    public Long getId() {return id;}
    public String getEmail() {return email;}
    public String getPassword() {return password;}
    public String getFullName() {return fullName;}
    public String getPhoneNumber() {return phoneNumber;}

    //set
    public void setId(Long id) {this.id=id;}
    public void setEmail(String email) {this.email = email;}
    public void setFullName(String fullName) {this.fullName = fullName;}
    public void setPassword(String password) {this.password = password;}
    public void setPhoneNumber(String phoneNumber) {this.phoneNumber = phoneNumber;}
}
