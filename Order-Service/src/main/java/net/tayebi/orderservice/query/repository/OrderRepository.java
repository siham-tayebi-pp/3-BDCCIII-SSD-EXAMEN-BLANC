package net.tayebi.orderservice.query.repository;

//import net.tayebi.customerservice.query.entities.Customer;
import net.tayebi.orderservice.query.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, String> {
    List<Order> findByCustomerId(String customerId);
}
