package net.tayebi.inventoryservice.query.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

package net.enset.inventory.query.entities;

import jakarta.persistence.*;
import lombok.*;
import net.tayebi.inventoryservice.enums.ProductStatus;
//import net.enset.inventory.enums.ProductStatus;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Product {
    @Id
    private String id;
    private String name;
    private double price;
    private int quantity;
    @Enumerated(EnumType.STRING)
    private ProductStatus status;
    private String categoryId;
}