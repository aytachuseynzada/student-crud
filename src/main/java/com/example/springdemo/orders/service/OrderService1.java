package com.example.springdemo.orders.service;

import com.example.springdemo.orders.dto.OrderRequestDto;
import com.example.springdemo.orders.dto.OrderResponseDto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService1 {
    public List<OrderResponseDto> getOrder() {
        OrderResponseDto orderResponseDto = new OrderResponseDto("123", "123");
        OrderResponseDto orderResponseDto2 = new OrderResponseDto("321", "321");

        List<OrderResponseDto> list = new ArrayList<>();
        list.add(orderResponseDto);
        list.add(orderResponseDto2);
        return list;
    }

    public void addOrder() {
        System.out.println("order added");
    }

    public OrderResponseDto getOrderById(String id) {
        if (id.equals("123")) {
            return new OrderResponseDto("ELECTRONIC", "123");
        } else {
            return new OrderResponseDto("CLOTHES", "345");
        }
    }
    public OrderResponseDto updateOrderById(String id, OrderRequestDto requestDto) {
        var data = new OrderResponseDto("ELECTRONIC", "123");
        data.setType(requestDto.getType());
        return data;
    }

}
