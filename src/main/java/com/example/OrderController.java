package com.example;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order")
public class OrderController {

    // Renamed to 'orders' to avoid conflict with the parameter name
    private List<Order> orders = new ArrayList<>();

    // 🔹 Home endpoint
    @GetMapping("/")
    public String home() {
        return "App Running";
    }

    // 🔹 CREATE
    @PostMapping
    public Order addOrder(@RequestBody Order order) {
        orders.add(order);
        return order;
    }

    // 🔹 READ
    @GetMapping
    public List<Order> getAllOrder() {
        return orders;
    }

    // 🔹 UPDATE
    @PutMapping("/{id}")
    public Order updateOrder(@PathVariable int id, @RequestBody Order updated) {
        for (Order o : orders) {
            if (o.getId() == id) {
                o.setName(updated.getName());
                o.setEmail(updated.getEmail());
                return o;
            }
        }
        return null;
    }

    // 🔹 DELETE
    @DeleteMapping("/{id}")
    public String deleteOrder(@PathVariable int id) {
        orders.removeIf(o -> o.getId() == id);
        return "Deleted Successfully";
    }
}
