package com.example.qlpt.dto.boardinghouse;

public class BoardingHouseResponse {
    private Long id;
    private String name;
    private String address;
    private String description;
    private Long ownerId;
    private String onwerName;
    public BoardingHouseResponse(Long id, String name, String address, String description, Long ownerId, String onwerName){
        this.id=id;
        this.name= name;
        this.address=address;
        this.description=description;
        this.ownerId=ownerId;
        this.onwerName=onwerName;
    }
    //getter

    public Long getId() {return id;}
    public String getName() {return name;}
    public String getAddress() {return address;}
    public String getDescription() {return description;}
    public Long getOwnerId() {return ownerId;}
    public String getOnwerName() {return onwerName;}
}
