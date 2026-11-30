package net.tayebi.inventoryservice.query.controllers;
import net.tayebi.inventoryservice.query.entities.Category;
import net.tayebi.inventoryservice.query.queries.GetAllCategoriesQuery;
import net.tayebi.inventoryservice.query.queries.GetCategoryByIdQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/queries/categories")
public class CategoryQueryController {

    private final QueryGateway queryGateway;

    public CategoryQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping
    public CompletableFuture<List<Category>> all() {
        return queryGateway.query(new GetAllCategoriesQuery(),
                ResponseTypes.multipleInstancesOf(Category.class));
    }

    @GetMapping("/{id}")
    public CompletableFuture<Category> byId(@PathVariable String id) {
        return queryGateway.query(new GetCategoryByIdQuery(id),
                ResponseTypes.instanceOf(Category.class));
    }
}