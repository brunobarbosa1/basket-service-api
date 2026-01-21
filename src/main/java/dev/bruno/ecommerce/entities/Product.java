package dev.bruno.ecommerce.entities;

import lombok.*;

import java.math.BigDecimal;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    private Long id;
    private String title;
    private BigDecimal price;
    private Integer quantity;
}
