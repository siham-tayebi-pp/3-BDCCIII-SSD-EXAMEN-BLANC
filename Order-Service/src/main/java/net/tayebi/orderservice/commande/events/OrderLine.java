package net.tayebi.orderservice.commande.events;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class OrderLine {
    private String productId;
    private int quantity;
    private double unitPrice;
    private double discount;

    @JsonIgnore
    public double getAmount() {
        return quantity * unitPrice * (1 - discount);
    }
}