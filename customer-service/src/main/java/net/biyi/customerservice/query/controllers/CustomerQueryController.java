
package net.biyi.customerservice.query.controllers;

import net.biyi.customerservice.query.entities.Customer;
import net.biyi.customerservice.query.queries.GetAllCustomersQuery;
import net.biyi.customerservice.query.queries.GetCustomerQuery;

import org.axonframework.messaging.queryhandling.gateway.QueryGateway;
import org.axonframework.messaging.responsetypes.ResponseTypes;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/customers")
public class CustomerQueryController {

    private final QueryGateway queryGateway;

    public CustomerQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping("/all")
    public CompletableFuture<List<Customer>> getAllCustomers() {

        return queryGateway.query(
                new GetAllCustomersQuery(),
                ResponseTypes.multipleInstancesOf(Customer.class)
        );
    }

    @GetMapping("/{id}")
    public CompletableFuture<Customer> getCustomer(@PathVariable String id) {

        return queryGateway.query(
                new GetCustomerQuery(id),
                ResponseTypes.instanceOf(Customer.class)
        );
    }
}
