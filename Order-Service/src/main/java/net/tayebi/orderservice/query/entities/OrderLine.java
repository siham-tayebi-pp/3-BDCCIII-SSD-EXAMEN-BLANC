package net.tayebi.orderservice.query.entities;

import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OrderLine {

    private String productId;
    private int quantity;
    private double unitPrice;
    private double discount;

    public double amount() {
        return quantity * unitPrice * (1 - discount);
    }
}