package dev.bruno.ecommerce.controller.dto.request;

import lombok.Builder;
import java.util.List;

@Builder
public record BasketRequest(
        Long clientId,
        List<ProductRequest> products
) {}