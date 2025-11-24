package com.example.cartservice.repository;

import com.example.cartservice.Model.CartModel;
import com.example.cartservice.entity.CartEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartRepository extends JpaRepository<CartEntity,Long> {
}
