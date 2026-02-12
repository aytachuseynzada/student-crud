package com.example.springdemo.orders.controller;

import com.example.springdemo.orders.dto.OrderRequestDto;
import com.example.springdemo.orders.dto.OrderResponseDto;
import com.example.springdemo.orders.service.OrderService1;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.Validator;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController1 {

    public final OrderService1 orderService1;

    @GetMapping
    public List<OrderResponseDto> getOrder() {
        return orderService1.getOrder();
        }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void addOrder(@RequestBody OrderRequestDto dto) {
        orderService1.addOrder();
    }

    @GetMapping("/{id}")
    public OrderResponseDto getOrderById(@PathVariable String id) {
        return orderService1.getOrderById(id);
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public OrderResponseDto deleteOrderById(@PathVariable String id) {
        return orderService1.getOrderById(id);
    }
    @PutMapping("/{id}")
    public OrderResponseDto updateOrderById(@PathVariable String id, @RequestBody OrderRequestDto dto) {
        return orderService1.updateOrderById(id,dto);
    }


    }

