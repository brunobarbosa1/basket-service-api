package dev.bruno.ecommerce.controller.dto.request;

import dev.bruno.ecommerce.entities.PaymentMethod;

public record PaymentRequest(
        PaymentMethod pay
) {
}
