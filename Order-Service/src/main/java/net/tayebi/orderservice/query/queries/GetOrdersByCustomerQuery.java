package net.tayebi.orderservice.query.queries;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class GetOrdersByCustomerQuery {
    private String customerId;
}