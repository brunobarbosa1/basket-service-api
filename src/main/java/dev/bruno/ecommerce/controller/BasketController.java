package dev.bruno.ecommerce.controller;

import dev.bruno.ecommerce.controller.dto.request.BasketRequest;
import dev.bruno.ecommerce.controller.dto.request.PaymentRequest;
import dev.bruno.ecommerce.entities.Basket;
import dev.bruno.ecommerce.service.BasketService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/basket")
public class BasketController {

    private final BasketService basketService;

    public BasketController(BasketService basketService) {
        this.basketService = basketService;
    }

    @GetMapping
    public ResponseEntity<List<Basket>> getBaskets() {
        return ResponseEntity.ok().body(basketService.getBaskets());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Basket> getBasketById(@PathVariable String id) {
        return ResponseEntity.ok(basketService.getBasketById(id));
    }

    @PostMapping
    public ResponseEntity<Basket> create(@RequestBody BasketRequest basket) {
        return ResponseEntity.status(HttpStatus.CREATED).body(basketService.create(basket));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Basket> update(@PathVariable String id, @RequestBody BasketRequest basket) {
        Basket basketUpdate = basketService.update(id, basket);
        return ResponseEntity.ok().body(basketUpdate);
    }

    @PutMapping("/{id}/pay")
    public ResponseEntity<Basket> paymentBasket(@PathVariable String id, @RequestBody PaymentRequest pay) {
        Basket paymentBasket = basketService.paymentBasket(id, pay);
        return ResponseEntity.ok().body(paymentBasket);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBasket(@PathVariable String id) {
        basketService.deleteBasket(id);
        return ResponseEntity.noContent().build();
    }
}
