package com.example.qlpt.entity.boardinghouse;

import com.example.qlpt.entity.user.User;
import jakarta.persistence.*;

@Entity
@Table(name = "boarding_house")
public class BoardingHouse {

    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "owner_id", nullable = false)
    private User owner;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String address;

    private String description;
    public BoardingHouse() {}
    //getter
    public Long getId() {return id;}
    public User getOwner() {return owner;}
    public String getName() {return name;}
    public String getAddress() {return address;}
    public String getDescription() {return description;}

    //setter
    public void setOwner(User owner) {this.owner = owner;}

    public void setName(String name) {this.name = name;}

    public void setAddress(String address) {this.address = address;}

    public void setDescription(String description) {this.description = description;}
}
