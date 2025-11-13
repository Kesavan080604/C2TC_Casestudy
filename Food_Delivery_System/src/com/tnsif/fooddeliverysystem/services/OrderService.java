package com.tnsif.fooddeliverysystem.services;

import com.tnsif.fooddeliverysystem.entities.*;
import java.util.*;

public class OrderService {
    private static int orderCounter = 1;
    private List<Order> orders = new ArrayList<>();

    public Order placeOrder(Customer customer) {
        Order order = new Order(orderCounter++, customer);
        for (Map.Entry<FoodItem, Integer> entry : customer.getCart().getItems().entrySet()) {
            order.addItem(entry.getKey(), entry.getValue());
        }
        orders.add(order);
        customer.getCart().getItems().clear();
        return order;
    }

    public List<Order> getOrders() {
        return orders;
    }
}

