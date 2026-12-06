package net.biyi.customerservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.annotation.TargetEntityId;


@Getter
@AllArgsConstructor
public class AddCustomerCommand {

    @TargetEntityId
    private String id;

    private String nom;
    private String adresse;
    private String email;
    private String telephone;
}