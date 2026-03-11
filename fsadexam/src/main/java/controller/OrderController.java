package com.klef.fsad.exam.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.model.Order;
import com.klef.fsad.exam.repository.OrderRepository;

@RestController
public class OrderController 
{
    @Autowired
    OrderRepository repo;

    @PostMapping("/add")
    public Order addOrder(@RequestBody Order o)
    {
        return repo.save(o);
    }

    @GetMapping("/view")
    public List<Order> viewOrders()
    {
        return repo.findAll();
    }
}