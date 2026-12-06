
package net.biyi.inventoryservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CreateProductCommand {

    private String categoryId;
    private String nom;
    private String description;
}
