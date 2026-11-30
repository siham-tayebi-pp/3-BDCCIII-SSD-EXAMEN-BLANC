package net.tayebi.inventoryservice.commande.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CategoryCreatedEvent{

    private String id;
    private String name;
    private String description;
}