package com.example.RoomioStayzy.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "housings")
@Data
public class Housing {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String address;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false, length = 15)
    private String contactPhone;

    @Column(nullable = false)
    private Double price;

    @Column(length = 255)
    private String acceptableVehicles;

    @Column(nullable = false)
    private Double latitude;

    @Column(nullable = false)
    private Double longitude;

    public HouseAction getHouseAction() {
        return houseAction;
    }

    public void setHouseAction(HouseAction houseAction) {
        this.houseAction = houseAction;
    }

    public HouseType getHouseType() {
        return houseType;
    }

    public void setHouseType(HouseType houseType) {
        this.houseType = houseType;
    }

    public List<Comment> getComments() {
        return comments;
    }

    public void setComments(List<Comment> comments) {
        this.comments = comments;
    }

    public List<Facility> getFacilities() {
        return facilities;
    }

    public void setFacilities(List<Facility> facilities) {
        this.facilities = facilities;
    }

    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String getImage_url() {
        return image_url;
    }

    public void setImage_url(String image_url) {
        this.image_url = image_url;
    }

    public String getCloseTime() {
        return closeTime;
    }

    public void setCloseTime(String closeTime) {
        this.closeTime = closeTime;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public String getAcceptableVehicles() {
        return acceptableVehicles;
    }

    public void setAcceptableVehicles(String acceptableVehicles) {
        this.acceptableVehicles = acceptableVehicles;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getContactPhone() {
        return contactPhone;
    }

    public void setContactPhone(String contactPhone) {
        this.contactPhone = contactPhone;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Column(name = "close_time")
    private String closeTime;

    @Column(name = "image_url")
    private String image_url;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.PENDING;

    @ManyToOne
    @JoinColumn(name = "owner_id", nullable = false)
    @JsonIgnore
    private User owner;

    @OneToMany(mappedBy = "housing", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Facility> facilities;

    @OneToMany(mappedBy = "housing", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Comment> comments = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    @Column(name = "house_type", nullable = false)
    private HouseType houseType;

    @Enumerated(EnumType.STRING)
    @Column(name = "house_action")
    private HouseAction houseAction;

    public Housing() {}

    public Housing(Long id, String name, String address, String description, String contactPhone, Double price, String acceptableVehicles, Double latitude, Double longitude, String closeTime, String image_url, HouseAction houseAction, Status status, User owner, List<Facility> facilities, List<Comment> comments, HouseType houseType) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.description = description;
        this.contactPhone = contactPhone;
        this.price = price;
        this.acceptableVehicles = acceptableVehicles;
        this.latitude = latitude;
        this.longitude = longitude;
        this.closeTime = closeTime;
        this.image_url = image_url;
        this.houseAction = houseAction;
        this.status = status;
        this.owner = owner;
        this.facilities = facilities;
        this.comments = comments;
        this.houseType = houseType;
    }
    public enum Status {
        PENDING, APPROVED, DISAPPROVED
    }

    public enum HouseType {
        STD,
        TWN,
        TRPL
    }

    public enum HouseAction {
        FOR_RENT,
        SALE
    }
}
