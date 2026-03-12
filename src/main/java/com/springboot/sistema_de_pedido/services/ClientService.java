package com.springboot.sistema_de_pedido.services;

import com.springboot.sistema_de_pedido.entities.Client;
import com.springboot.sistema_de_pedido.repositories.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

    public Client createClient(Client client){
        return clientRepository.save(client);
    }

    public List<Client> findAll(){
        return clientRepository.findAll();
    }

    public Client findById(Long id){
        if (!clientRepository.existsById(id)) {
            Optional<Client> obj = clientRepository.findById(id);
            return obj.get();
        }
        throw new IllegalArgumentException("Client not found");
    }

    public void deleteById(Long id){
        if (!clientRepository.existsById(id)) {
            clientRepository.deleteById(id);
        }
        throw new IllegalArgumentException("Client not found");
    }
}
