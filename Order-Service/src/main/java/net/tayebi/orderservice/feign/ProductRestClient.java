package net.tayebi.orderservice.feign;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import feign.FeignException;
import lombok.AllArgsConstructor;
import net.tayebi.orderservice.model.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "INVENTORY-SERVICE")


public interface ProductRestClient {

    @GetMapping("/queries/products/{id}")
    @CircuitBreaker(name = "inventory-service", fallbackMethod = "productFallback")
    Product findById(@PathVariable("id") String id);

    default Product productFallback(String id, Exception e) {
        if (e instanceof FeignException.NotFound)
            throw new IllegalArgumentException("Produit introuvable : " + id);
        throw new IllegalStateException("Service inventaire indisponible, commande refusée");
    }
}