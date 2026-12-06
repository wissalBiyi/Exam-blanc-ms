
package net.biyi.customerservice.commands.aggregates;

import lombok.extern.slf4j.Slf4j;
import net.biyi.customerservice.commands.commands.AddCustomerCommand;
import net.biyi.customerservice.commands.events.CustomerCreatedEvent;

import org.axonframework.extension.spring.stereotype.EventSourced;
import org.axonframework.eventsourcing.annotation.EventSourcingHandler;
import org.axonframework.eventsourcing.annotation.reflection.EntityCreator;
import org.axonframework.messaging.commandhandling.annotation.CommandHandler;
import org.axonframework.messaging.eventhandling.gateway.EventAppender;

@EventSourced(tagKey = "id")
@Slf4j
public class CustomerAggregate {

    private String customerId;
    private String nom;
    private String adresse;
    private String email;
    private String telephone;

    @EntityCreator
    public CustomerAggregate() {
    }

    // Création du client
    @CommandHandler
    public static String handle(
            AddCustomerCommand command,
            EventAppender eventAppender) {

        log.info("######## AddCustomerCommand Received ########");

        eventAppender.append(
                new CustomerCreatedEvent(
                        command.getId(),
                        command.getNom(),
                        command.getAdresse(),
                        command.getEmail(),
                        command.getTelephone()
                )
        );

        return command.getId();
    }

    // Mise à jour après création
    @EventSourcingHandler
    public void on(CustomerCreatedEvent event) {

        log.info("######## CustomerCreatedEvent occurred ########");

        this.customerId = event.getId();
        this.nom = event.getNom();
        this.adresse = event.getAdresse();
        this.email = event.getEmail();
        this.telephone = event.getTelephone();
    }
}
