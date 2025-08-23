package com.example.aop.service;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

public class UserService {

    @Getter
    @Setter
    @AllArgsConstructor
    public class User{

        private String name;
        private int age;
        private String address;
    }

    private User user;

    public void login(){
        System.out.println("User is logging");
    }
}
