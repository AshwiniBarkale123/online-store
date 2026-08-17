package com.example.onlinestore.service;

import com.example.onlinestore.entity.Product;

import java.util.List;

public interface ProductService {

    List<Product> getAllProducts();

    Product getProductById(Long id);

}