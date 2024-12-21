package com.example.RoomioStayzy.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class HousingDTO {
    private String name;
    private String address;
    private String description;
    private String contactPhone;
    private Double price;
    private String acceptableVehicles;
    private Double latitude;
    private Double longitude;
    private String closeTime;
    private Long ownerId;
}
