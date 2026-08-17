package com.example.onlinestore.service;

import com.example.onlinestore.entity.User;

public interface UserService {

    User register(User user);

    User login(String email, String password);
}