package net.tayebi.orderservice.commande.commandes;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.tayebi.orderservice.commande.events.OrderLine;   // ✅ même type que le service et le contrôleur
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.time.Instant;
import java.util.List;

@Getter
@AllArgsConstructor
public class CreateOrderCommand {
    @TargetAggregateIdentifier
    private String id;
    private String customerId;
    private Instant deliveryDate;
    private String deliveryAddress;
    private List<OrderLine> lines;
}