package com.zepto.zepto_backend.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

/*
    One of object of warehouseitem model represent a warehouse Item
    and that object contains all the details  of warehouse item
 */
@Table(name = "warehouseitems")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class WareHouseItem {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    UUID id;
    UUID wid;
    UUID pid;
    double basePrice;
    double discount;
    int totalQuantity;
}
