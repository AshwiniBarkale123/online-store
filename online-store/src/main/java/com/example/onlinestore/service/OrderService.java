package com.example.onlinestore.service;

import com.example.onlinestore.entity.Order;

import java.util.List;

public interface OrderService {

    void placeOrder(Order order);

    List<Order> getOrders();

}
