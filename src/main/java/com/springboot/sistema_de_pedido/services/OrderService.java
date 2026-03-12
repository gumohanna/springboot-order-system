package com.springboot.sistema_de_pedido.services;

import com.springboot.sistema_de_pedido.entities.Order;
import com.springboot.sistema_de_pedido.repositories.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public Order saveOrder (Order order) {
        return orderRepository.save(order);
    }

    public List<Order> findAll(){
        return orderRepository.findAll();
    }

    public Order findById(Long id){
        if (!orderRepository.existsById(id)) {
            Optional<Order> obj = orderRepository.findById(id);
            return obj.get();
        }
        throw new IllegalArgumentException("Order not found");
    }

    public void deleteById(Long id){
        if (!orderRepository.existsById(id)) {
            orderRepository.deleteById(id);
        }
        throw new IllegalArgumentException("Order not found");
    }
}
