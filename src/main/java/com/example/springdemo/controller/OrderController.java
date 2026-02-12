package com.example.springdemo.controller;

import com.example.springdemo.entity.Order;
import com.example.springdemo.service.OrderService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/ms14")
public class OrderController {

    public final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/all")
    public List<Order> getOrders() {

        return orderService.getOrders();
    }

    @DeleteMapping("/sagol")
    public void deleteName() {
        System.out.println("delete name");
    }
}

