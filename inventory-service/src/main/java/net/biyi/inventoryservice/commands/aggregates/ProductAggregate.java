
package net.biyi.inventoryservice.commands.aggregates;

import net.biyi.inventoryservice.commands.commands.CreateProductCommand;
import net.biyi.inventoryservice.commands.events.ProductCreatedEvent;

import org.axonframework.extension.spring.stereotype.EventSourced;
import org.axonframework.eventsourcing.annotation.EventSourcingHandler;
import org.axonframework.eventsourcing.annotation.reflection.EntityCreator;
import org.axonframework.messaging.commandhandling.annotation.CommandHandler;
import org.axonframework.messaging.eventhandling.gateway.EventAppender;

@EventSourced(tagKey = "productId")
public class ProductAggregate {

    private String productId;
    private String nom;
    private Double prix;
    private Integer quantite;
    private String categoryId;

    @EntityCreator
    public ProductAggregate() {
    }

    @CommandHandler
    public static String handle(
            CreateProductCommand command,
            EventAppender eventAppender
    ) {
        ProductCreatedEvent event = new ProductCreatedEvent(
                command.getProductId(),
                command.getNom(),
                command.getPrix(),
                command.getQuantite(),
                command.getCategoryId()
        );

        eventAppender.append(event);

        return command.getProductId();
    }

    @EventSourcingHandler
    public void on(ProductCreatedEvent event) {
        this.productId = event.getProductId();
        this.nom = event.getNom();
        this.prix = event.getPrix();
        this.quantite = event.getQuantite();
        this.categoryId = event.getCategoryId();
    }
}
