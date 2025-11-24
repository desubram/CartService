package com.example.cartservice.FeignClient;

import com.example.cartservice.Model.CartModel;
import com.example.cartservice.Model.OrderMdlCart;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name="OrderService",url = "http://localhost:9191")
public interface OrderServiceFeignClient {

   @PostMapping("/order/createOrder")
   OrderMdlCart placeOrder(@RequestBody CartModel cartModel);
}
