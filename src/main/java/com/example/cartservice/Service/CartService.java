package com.example.cartservice.Service;

import com.example.cartservice.Model.CartModel;
import com.example.cartservice.entity.CartEntity;
import com.example.cartservice.repository.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;


    public List<CartModel> getAllCartList() {
        return CartModel.convertToCartModelList(cartRepository.findAll());
    }

    public void deleteCartById(long cartId) {
        cartRepository.findById(cartId).ifPresent(cartEntity ->
        {cartRepository.deleteById(cartId);});

    }

    public Optional<CartEntity> getCartById(long cartId) {
        return cartRepository.findById(cartId);
    }

    public void addProductInTheCart(CartModel cartModel) {
        cartRepository.save(CartModel.convertToCartEntity(cartModel));
    }

    public void emptyCart() {
        cartRepository.deleteAll();
    }

    public void placeOrder(CartModel cartModel) {

    }
}
