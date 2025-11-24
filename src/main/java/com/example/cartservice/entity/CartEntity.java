package com.example.cartservice.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class CartEntity {

    @Id
    @GeneratedValue
    private long cartId;
    private String productName;
    private String productPrice;
    private int noOfQuantity;
    private long productId;
    private long userId;

}
