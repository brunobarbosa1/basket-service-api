package dev.bruno.ecommerce.controller.dto.response;

import java.io.Serializable;
import java.math.BigDecimal;

public record PlatzStoreClientResponse (
        Long id,
        String title,
        BigDecimal price

) implements Serializable {
}
