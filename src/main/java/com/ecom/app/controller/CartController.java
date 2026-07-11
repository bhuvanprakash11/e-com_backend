package com.ecom.app.controller;


import com.ecom.app.dto.CartItemRequest;
import com.ecom.app.model.CartItem;
import com.ecom.app.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @PostMapping
    public ResponseEntity<String> addToCart(@RequestHeader("X-User-Id") String userId , @RequestBody CartItemRequest request){
        if (!cartService.addToCart(userId,request)){
            return ResponseEntity.badRequest().body("product out of stock or user not found or product not found");
        }
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("items/{productId}")
    public ResponseEntity<Void> removeFromCart(
          @RequestHeader("X-User-Id")  String userId,
           @PathVariable Long productId
    ){
       boolean deleted = cartService.deleteItemFromCart(userId , productId);
        return deleted ? ResponseEntity.noContent().build() :
                ResponseEntity.notFound().build();
    }

    @GetMapping("/get")
    public ResponseEntity<List<CartItem>> getAllCartItem(
            @RequestHeader("X-User-Id") String userId
    ){

        return ResponseEntity.ok(cartService.getCart(userId));
    }




}
