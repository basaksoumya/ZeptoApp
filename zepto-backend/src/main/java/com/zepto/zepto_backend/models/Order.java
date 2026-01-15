package com.zepto.zepto_backend.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    UUID id;
    LocalDateTime orderPlacedTime;
    String paymentMethod;
    // Consumer is nothing but user.
    // What kind of relationship will be between yout order model and user model i.e. consumer
    @ManyToOne
    User consumer;
    @ManyToOne
    WareHouse wareHouse;
}
