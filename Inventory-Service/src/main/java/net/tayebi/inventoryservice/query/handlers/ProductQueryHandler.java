package net.tayebi.inventoryservice.query.handlers;

import net.tayebi.inventoryservice.query.entities.Category;
import net.tayebi.inventoryservice.query.entities.Product;
import net.tayebi.inventoryservice.query.queries.GetAllCategoriesQuery;
import net.tayebi.inventoryservice.query.queries.GetAllProductsQuery;
import net.tayebi.inventoryservice.query.queries.GetCategoryByIdQuery;
import net.tayebi.inventoryservice.query.queries.GetProductByIdQuery;
import net.tayebi.inventoryservice.query.repository.CategoryRepository;
import net.tayebi.inventoryservice.query.repository.ProductRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProductQueryHandler {

    private final ProductRepository repository;

    public ProductQueryHandler(ProductRepository repository) {
        this.repository = repository;
    }

    @QueryHandler
    public List<Product> handle(GetAllProductsQuery query) {
        return repository.findAll();
    }

    @QueryHandler
    public Product handle(GetProductByIdQuery query) {
        return repository.findById(query.getId())
                .orElseThrow(() -> new RuntimeException("Produit introuvable : " + query.getId()));
    }
}