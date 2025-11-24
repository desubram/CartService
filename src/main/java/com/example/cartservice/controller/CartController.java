package com.example.cartservice.controller;

import com.example.cartservice.FeignClient.OrderServiceFeignClient;
import com.example.cartservice.Model.CartModel;
import com.example.cartservice.Model.OrderMdlCart;
import com.example.cartservice.Service.CartService;
import com.example.cartservice.entity.CartEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private OrderServiceFeignClient orderServiceFeignClient;

    @GetMapping("/getAllICartList")
    public ResponseEntity<List<CartModel>> getAllICartList()
    {
        return ResponseEntity.ok(cartService.getAllCartList());
    }

    @PostMapping("/addProductInTheCart")
    public ResponseEntity<?> addProductInTheCart(@RequestBody CartModel cartModel)
    {
        System.out.println("Adding product in the cart"+cartModel);
        cartService.addProductInTheCart(cartModel);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/placeOrder")
    public ResponseEntity<OrderMdlCart> placeOrder(@RequestBody CartModel cartModel)
    {
        OrderMdlCart orderMdlCart = orderServiceFeignClient.placeOrder(cartModel);
        if(orderMdlCart!=null && orderMdlCart.getOrderStatus()!=null){
            if(orderMdlCart.getOrderStatus().equals("CREATED")){
                orderMdlCart.setOrderMessage("Order has been created Successfully");
            }
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(orderMdlCart);
    }

    @DeleteMapping("/deleteCart/{cartId}")
    public ResponseEntity<?> deleteCart(@PathVariable long cartId)
    {
        cartService.deleteCartById(cartId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/getCartById/{cartId}")
    public ResponseEntity<?> getCartById(@PathVariable long cartId) {
        return cartService.getCartById(cartId).map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }




    @DeleteMapping("/emptyCart")
    public ResponseEntity<?> deleteCart()
    {
        cartService.emptyCart();
        return ResponseEntity.ok().build();
    }
}
