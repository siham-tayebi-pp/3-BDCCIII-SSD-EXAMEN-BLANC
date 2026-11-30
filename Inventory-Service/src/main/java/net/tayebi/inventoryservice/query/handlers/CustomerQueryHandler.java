package net.tayebi.inventoryservice.query.handlers;

import net.tayebi.customerservice.query.entities.Customer;
import net.tayebi.customerservice.query.queries.GetAllCustomersQuery;
import net.tayebi.customerservice.query.queries.GetCustomerByIdQuery;
import net.tayebi.customerservice.query.repository.CustomerRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CustomerQueryHandler {

    private final CustomerRepository repository;

    public CustomerQueryHandler(CustomerRepository repository) {
        this.repository = repository;
    }

    @QueryHandler
    public List<Customer> handle(GetAllCustomersQuery query) {
        return repository.findAll();
    }

    @QueryHandler
    public Customer handle(GetCustomerByIdQuery query) {
        return repository.findById(query.getId())
                .orElseThrow(() -> new RuntimeException("Client introuvable : " + query.getId()));
    }
}