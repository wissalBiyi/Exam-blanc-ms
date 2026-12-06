package net.biyi.customerservice.commands.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class CustomerCreatedEvent {
    private String id;
    private String nom;
    private String adresse;
    private String email;
    private String telephone;
}