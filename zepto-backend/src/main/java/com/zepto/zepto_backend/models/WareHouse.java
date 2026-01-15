package com.zepto.zepto_backend.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class WareHouse {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    UUID id;
    // WareHouse model we will have another field called Location
    // What will be the relationship between WareHouse and Location model from warehouse of pov.
    @OneToOne
    Location location;
    // WareHouse Admin -> One warehouse will have one admin and admin is nothing but your User model
    @OneToOne
    User warehouseAdmin;
    String email;
    Long contactNumber;
    @OneToMany
    List<WareHouseItem> warehouseItems;
}
