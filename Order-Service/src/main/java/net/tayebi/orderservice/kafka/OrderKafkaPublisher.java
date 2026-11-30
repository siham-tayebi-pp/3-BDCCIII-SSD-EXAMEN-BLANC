package net.tayebi.orderservice.kafka;
//package net.tayebi.orderservice.kafka;

import net.tayebi.orderservice.commande.dto.OrderEventDTO;
import net.tayebi.orderservice.commande.events.OrderCreatedEvent;
import net.tayebi.orderservice.commande.events.OrderLine;
import org.axonframework.eventhandling.EventHandler;
//import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Component;

@Component
public class OrderKafkaPublisher {
@Autowired
    private  StreamBridge streamBridge;



    @EventHandler
    public void on(OrderCreatedEvent event) {
        double total = event.getLines().stream().mapToDouble(OrderLine::getAmount).sum();
        streamBridge.send("orders-topic", new OrderEventDTO(event.getId(), total));
    }
}