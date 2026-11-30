package net.tayebi.orderservice.commande.services;


import net.tayebi.orderservice.commande.controllers.OrderCommandController.OrderLineRequest;
import net.tayebi.orderservice.commande.events.OrderLine;
import net.tayebi.orderservice.feign.CustomerRestClient;
import net.tayebi.orderservice.feign.ProductRestClient;
import net.tayebi.orderservice.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderValidationService {
    @Autowired
    private  CustomerRestClient customerClient;
    @Autowired
    private final ProductRestClient productClient;



    public List<OrderLine> validateAndBuildLines(String customerId, List<OrderLineRequest> requests) {
        // Lève une exception si le client n'existe pas
        customerClient.findById(customerId);

        if (requests == null || requests.isEmpty())
            throw new IllegalArgumentException("Une commande doit contenir au moins une ligne");

        List<OrderLine> lines = new ArrayList<>();
        for (OrderLineRequest r : requests) {
            if (r.quantity() <= 0)
                throw new IllegalArgumentException("La quantité doit être positive");
            if (r.discount() < 0 || r.discount() > 1)
                throw new IllegalArgumentException("La remise doit être comprise entre 0 et 1");

            Product product = productClient.findById(r.productId());
            if (!"DISPONIBLE".equals(product.getStatus()))
                throw new IllegalStateException("Produit non disponible : " + product.getName());
            if (product.getQuantity() < r.quantity())
                throw new IllegalStateException("Stock insuffisant pour " + product.getName());

            // Le prix est lu dans l'inventaire, jamais fourni par le client
            lines.add(new OrderLine(product.getId(), r.quantity(), product.getPrice(), r.discount()));
        }
        return lines;
    }
}
