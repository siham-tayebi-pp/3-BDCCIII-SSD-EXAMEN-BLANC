package net.tayebi.customerservice.query.handlers;

import lombok.extern.slf4j.Slf4j;

import net.tayebi.customerservice.commande.events.CustomerCreatedEvent;
import net.tayebi.customerservice.query.entities.Customer;
import net.tayebi.customerservice.query.repository.CustomerRepository;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.axonframework.queryhandling.QueryUpdateEmitter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerEventHandler {

    private final CustomerRepository repository;

    public CustomerEventHandler(CustomerRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    public void on(CustomerCreatedEvent event) {
        repository.save(Customer.builder()
                .id(event.getId()).name(event.getName()).address(event.getAddress())
                .email(event.getEmail()).phone(event.getPhone()).build());
    }
}