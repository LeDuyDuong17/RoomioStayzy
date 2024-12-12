package com.example.RoomioStayzy.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "facilities")
@Data
public class Facility {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "housing_id", nullable = false)
    private Housing housing;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false)
    private Boolean available = true;

    @Column
    private Double cost;
}