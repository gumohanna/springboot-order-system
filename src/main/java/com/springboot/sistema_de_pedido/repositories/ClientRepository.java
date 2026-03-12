package com.springboot.sistema_de_pedido.repositories;

import com.springboot.sistema_de_pedido.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
