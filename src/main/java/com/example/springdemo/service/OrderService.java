package com.example.springdemo.service;

import com.example.springdemo.entity.Order;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {
    public String getName(){
        return "SALAM";
    }


    public List<Order> getOrders(){
        Order o = new Order("TEST", "CLOTHING");
        Order o2 = new Order("TEST2", "TV");

        List<Order> orders = new ArrayList<>();
        orders.add(o);
        orders.add(o2);
        return orders;
    }
}
