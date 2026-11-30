package net.tayebi.orderservice.feign;

import feign.FeignException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import net.tayebi.orderservice.model.Customer;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "CUSTOMER-SERVICE")
public interface CustomerRestClient {

    @GetMapping("/queries/customers/{id}")
    @CircuitBreaker(name = "customer-service", fallbackMethod = "customerFallback")
    Customer findById(@PathVariable("id") String id);

    default Customer customerFallback(String id, Exception e) {
        // Client absent : on le signale comme erreur métier, et non comme panne
        if (e instanceof FeignException.NotFound)
            throw new IllegalArgumentException("Client introuvable : " + id);
        throw new IllegalStateException("Service client indisponible, commande refusée");
    }
}