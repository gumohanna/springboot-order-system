package com.springboot.sistema_de_pedido.repositories;

import com.springboot.sistema_de_pedido.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
