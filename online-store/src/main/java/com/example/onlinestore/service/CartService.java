package com.example.onlinestore.service;

import com.example.onlinestore.entity.Cart;

import java.util.List;

public interface CartService {

    void addToCart(Cart cart);

    List<Cart> getCartItems();

}