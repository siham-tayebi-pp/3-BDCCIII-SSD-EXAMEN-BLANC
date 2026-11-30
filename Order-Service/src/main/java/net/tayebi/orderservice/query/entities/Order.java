package net.tayebi.orderservice.query.entities;

import jakarta.persistence.*;
import lombok.*;
import net.tayebi.orderservice.query.enums.OrderStatus;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")   // "order" est un mot réservé SQL
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Order {

    @Id
    private String id;
    private String customerId;
    private Instant orderDate;
    private Instant deliveryDate;
    private String deliveryAddress;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    @Builder.Default
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "order_lines", joinColumns = @JoinColumn(name = "order_id"))
    private List<OrderLine> lines = new ArrayList<>();

    public double getTotal() {
        return lines.stream().mapToDouble(OrderLine::amount).sum();
    }
}