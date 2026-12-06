
package net.biyi.customerservice.query.handlers;

import net.biyi.customerservice.query.entities.Customer;
import net.biyi.customerservice.query.queries.GetAllCustomersQuery;
import net.biyi.customerservice.query.queries.GetCustomerQuery;
import net.biyi.customerservice.query.repositories.CustomerRepository;

import org.axonframework.messaging.queryhandling.annotation.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CustomerQueryHandler {

    private final CustomerRepository customerRepository;

    public CustomerQueryHandler(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // Récupérer tous les clients
    @QueryHandler
    public List<Customer> on(GetAllCustomersQuery query) {
        return customerRepository.findAll();
    }

    // Récupérer un client par son identifiant
    @QueryHandler
    public Customer on(GetCustomerQuery query) {
        return customerRepository.findById(query.getId()).orElse(null);
    }
}
