package com.example.qlpt.dto.boardinghouse;

public class BoardingHouseRequest {
    private String name;
    private String address;
    private String description;

    //get

    public String getName() {return name;}
    public String getAddress() {return address;}
    public String getDescription() {return description;}

    //set

    public void setName(String name) {this.name = name;}
    public void setAddress(String address) {this.address = address;}
    public void setDescription(String description) {this.description = description;}
}
