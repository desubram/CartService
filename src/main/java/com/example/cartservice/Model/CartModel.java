package com.example.cartservice.Model;

import com.example.cartservice.entity.CartEntity;
import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.stream.Collectors;

@Data
@Builder
public class CartModel {

    private long cartId;
    private String productName;
    private String productPrice;
    private int noOfQuantity;
    private long productId;
    private long userId;


    public static CartEntity convertToCartEntity(CartModel cartModel)
    {
        return new CartEntity(cartModel.getCartId(), cartModel.getProductName(),cartModel.getProductPrice(),
                cartModel.getNoOfQuantity(),cartModel.getProductId(),cartModel.getUserId());

    }

    public static List<CartEntity> convertToCartEntityList(List<CartModel> cartModelList)
    {
        return cartModelList.stream().map(CartModel::convertToCartEntity).collect(Collectors.toList());
    }

    public static CartModel convertToCartModel(CartEntity cartEntity)
    {
        return new CartModel(cartEntity.getCartId(), cartEntity.getProductName()
                ,cartEntity.getProductPrice(), cartEntity.getNoOfQuantity(), cartEntity.getProductId()
        ,cartEntity.getUserId());
    }

    public static List<CartModel> convertToCartModelList(List<CartEntity> cartEntityList)
    {
        return cartEntityList.stream().map(CartModel::convertToCartModel).collect(Collectors.toList());
    }
}
