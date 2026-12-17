package kh.edu.istad.b02m2stockms.dio;

import java.math.BigDecimal;

public record ProductResponse(
        Integer id,
        String name,
        String description,
        BigDecimal price,
        Integer quantity,
        Boolean isAvailable,
        Integer categoryId,
        String categoryName
) {
}
