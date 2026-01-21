package dev.bruno.ecommerce.controller;

import dev.bruno.ecommerce.controller.request.BasketRequest;
import dev.bruno.ecommerce.entities.Basket;
import dev.bruno.ecommerce.service.BasketService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/basket")
public class BasketController {

    private final BasketService basketService;

    public BasketController(BasketService basketService) {
        this.basketService = basketService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Basket> getBasketById(@PathVariable String id) {
        return ResponseEntity.ok(basketService.getBasketById(id));
    }

    @PostMapping
    public ResponseEntity<Basket> create(@RequestBody BasketRequest basket) {
        return ResponseEntity.status(HttpStatus.CREATED).body(basketService.create(basket));
    }

}
