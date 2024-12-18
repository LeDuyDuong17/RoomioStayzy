package com.example.RoomioStayzy.entities;

import jakarta.persistence.*;
import lombok.Data;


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
    private Double price;  // Thêm trường giá vào đây
    @Column(length = 255)
    private String acceptableVehicles;

    @Column(nullable = false)
    private Double latitude;

    @Column(nullable = false)
    private Double longitude;

    @Column(name = "close_time")
    private String closeTime;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.PENDING;

    @ManyToOne
    @JoinColumn(name = "owner_id", nullable = false)
    private User owner;

    @OneToMany(mappedBy = "housing", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Facility> facilities;

    public Housing(){}

    public Housing(List<Facility> facilities, User owner, Status status, String closeTime, Double longitude, Double latitude, String acceptableVehicles, Double price, String contactPhone, String description, String address, String name, Long id) {
        this.facilities = facilities;
        this.owner = owner;
        this.status = status;
        this.closeTime = closeTime;
        this.longitude = longitude;
        this.latitude = latitude;
        this.acceptableVehicles = acceptableVehicles;
        this.price = price;
        this.contactPhone = contactPhone;
        this.description = description;
        this.address = address;
        this.name = name;
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getContactPhone() {
        return contactPhone;
    }

    public void setContactPhone(String contactPhone) {
        this.contactPhone = contactPhone;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getAcceptableVehicles() {
        return acceptableVehicles;
    }

    public void setAcceptableVehicles(String acceptableVehicles) {
        this.acceptableVehicles = acceptableVehicles;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public String getCloseTime() {
        return closeTime;
    }

    public void setCloseTime(String closeTime) {
        this.closeTime = closeTime;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }

    public List<Facility> getFacilities() {
        return facilities;
    }

    public void setFacilities(List<Facility> facilities) {
        this.facilities = facilities;
    }

    public enum Status {
        PENDING, APPROVED, DISAPPROVED
    }
}