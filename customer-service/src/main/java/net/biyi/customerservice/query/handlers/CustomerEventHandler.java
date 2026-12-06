package net.biyi.customerservice.query.handlers;

import lombok.extern.slf4j.Slf4j;

import net.biyi.customerservice.commands.events.CustomerCreatedEvent;
import net.biyi.customerservice.query.entities.Customer;
import net.biyi.customerservice.query.repositories.CustomerRepository;

import org.axonframework.messaging.eventhandling.annotation.EventHandler;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class CustomerEventHandler {

    private final CustomerRepository customerRepository;

    public CustomerEventHandler(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @EventHandler
    public void on(CustomerCreatedEvent event) {

        log.info("========= Query Side CustomerCreatedEvent Received =========");

        Customer customer = new Customer(
                event.getId(),
                event.getNom(),
                event.getAdresse(),
                event.getEmail(),
                event.getTelephone()
        );

        customerRepository.save(customer);
    }
}
