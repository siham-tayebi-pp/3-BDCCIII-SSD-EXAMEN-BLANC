package net.tayebi.inventoryservice.query.handlers;

import net.tayebi.inventoryservice.query.entities.Category;
import net.tayebi.inventoryservice.query.queries.GetAllCategoriesQuery;
import net.tayebi.inventoryservice.query.queries.GetCategoryByIdQuery;
import net.tayebi.inventoryservice.query.repository.CategoryRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CategoryQueryHandler {

    private final CategoryRepository repository;

    public CategoryQueryHandler(CategoryRepository repository) {
        this.repository = repository;
    }

    @QueryHandler
    public List<Category> handle(GetAllCategoriesQuery query) {
        return repository.findAll();
    }

    @QueryHandler
    public Category handle(GetCategoryByIdQuery query) {
        return repository.findById(query.getId())
                .orElseThrow(() -> new RuntimeException("Catégorie introuvable : " + query.getId()));
    }
}