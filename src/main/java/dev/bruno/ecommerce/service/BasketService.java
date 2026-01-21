package dev.bruno.ecommerce.service;

import dev.bruno.ecommerce.client.response.PlatzStoreClientResponse;
import dev.bruno.ecommerce.controller.request.BasketRequest;
import dev.bruno.ecommerce.controller.request.ProductRequest;
import dev.bruno.ecommerce.entities.Basket;
import dev.bruno.ecommerce.entities.Product;
import dev.bruno.ecommerce.entities.StatusBasket;
import dev.bruno.ecommerce.repository.BasketRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BasketService {

    private final BasketRepository basketRepository;
    private final ProductService productService;

    public BasketService(BasketRepository basketRepository,  ProductService productService) {
        this.basketRepository = basketRepository;
        this.productService = productService;
    }

    public Basket getBasketById(String id) {
        return basketRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Basket not found"));
    }

    public Basket create(BasketRequest request) {

        basketRepository.findByClientAndStatus(request.clientId(), StatusBasket.OPEN)
                .ifPresent(basket -> {
                    throw new IllegalStateException("Basket already exists");
                });

        List<Product> productList = new ArrayList<>();

        request.products().forEach(product -> {
            PlatzStoreClientResponse platzStoreClientResponse = productService.buscarProdutosPorId(product.id());

            productList.add(
                    Product.builder()
                    .id(platzStoreClientResponse.id())
                    .title(platzStoreClientResponse.title())
                    .price(platzStoreClientResponse.price())
                    .quantity(product.quantity())
                    .build()
            );
        });

        Basket basket = Basket
                .builder()
                .client(request.clientId())
                .status(StatusBasket.OPEN)
                .products(productList)
                .build();

        basket.calculateTotalPrice();

        return basketRepository.save(basket);
    }
}
