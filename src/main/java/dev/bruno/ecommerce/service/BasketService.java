package dev.bruno.ecommerce.service;

import dev.bruno.ecommerce.controller.dto.response.PlatzStoreClientResponse;
import dev.bruno.ecommerce.controller.dto.request.BasketRequest;
import dev.bruno.ecommerce.controller.dto.request.PaymentRequest;
import dev.bruno.ecommerce.entities.Basket;
import dev.bruno.ecommerce.entities.Product;
import dev.bruno.ecommerce.entities.StatusBasket;
import dev.bruno.ecommerce.exceptions.BasketNotFoundException;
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


    public List<Basket> getBaskets() {
        return basketRepository.findAll();
    }

    public Basket getBasketById(String id) {
        return basketRepository.findById(id)
                .orElseThrow(() -> new BasketNotFoundException("Basket not found"));
    }

    public Basket create(BasketRequest request) {
        basketRepository.findByClientAndStatus(request.clientId(), StatusBasket.OPEN)
                .ifPresent(basket -> {
                    throw new IllegalStateException("Cliente possui outra Basket aberta");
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

    public Basket update(String id, BasketRequest request) {
        Basket basketUpdate = basketRepository.findById(id)
                .orElseThrow(() -> new BasketNotFoundException("Basket not found"));

        List<Product> productUpdate = new ArrayList<>();
        request.products().forEach(product -> {
            PlatzStoreClientResponse platzStoreClientResponse = productService.buscarProdutosPorId(product.id());
            productUpdate.add(
                    Product.builder()
                            .id(platzStoreClientResponse.id())
                            .title(platzStoreClientResponse.title())
                            .price(platzStoreClientResponse.price())
                            .quantity(product.quantity())
                            .build());
        });
        basketUpdate.setProducts(productUpdate);
        basketUpdate.calculateTotalPrice();
        return basketRepository.save(basketUpdate);
    }


    public Basket paymentBasket(String id, PaymentRequest paymentRequest) {
        Basket basket = basketRepository.findById(id)
                .orElseThrow(() -> new BasketNotFoundException("Basket not found"));

        basket.setPaymentMethod(paymentRequest.pay());
        basket.setStatus(StatusBasket.SOLD);
        return basketRepository.save(basket);
    }


    public void deleteBasket(String id) {
        basketRepository.findById(id)
                .orElseThrow(() -> new BasketNotFoundException("Basket not found"));

        basketRepository.deleteById(id);
    }
}
