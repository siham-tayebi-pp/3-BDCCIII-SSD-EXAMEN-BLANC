package net.tayebi.inventoryservice.query.repository;

import net.tayebi.inventoryservice.query.entities.Category;
import net.tayebi.inventoryservice.query.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, String> {
}
