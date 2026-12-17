package kh.edu.istad.b02m2stockms.controller;

import kh.edu.istad.b02m2stockms.dio.ProductResponse;
import kh.edu.istad.b02m2stockms.model.Product;
import kh.edu.istad.b02m2stockms.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping
    public List<ProductResponse> getAll() {
        return productRepository.findAll().stream()
                .map(ProductController::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public ProductResponse getById(@PathVariable Integer id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));
        return toResponse(product);
    }

    @GetMapping("/available")
    public List<ProductResponse> getAvailable(
            @RequestParam(defaultValue = "true") Boolean isAvailable,
            @RequestParam(defaultValue = "0") Integer minimumQuantity
    ) {
        return productRepository.findAvailableProduct(isAvailable, minimumQuantity).stream()
                .map(ProductController::toResponse)
                .toList();
    }

    private static ProductResponse toResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPriceOut(),
                product.getAlertQuantity(),
                product.getIsAvailable(),
                product.getCategory() == null ? null : product.getCategory().getId(),
                product.getCategory() == null ? null : product.getCategory().getName()
        );
    }
}
