package kh.edu.istad.b02m2stockms.repository;

import kh.edu.istad.b02m2stockms.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {
    @Query("""
SELECT p
FROM Product p
WHERE p.isAvailable = ?1 AND p.alertQuantity > ?2
"""
    )
    List<Product>findAvailableProduct(Boolean isAvailable,Integer quantity);
}
