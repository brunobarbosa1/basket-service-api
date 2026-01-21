package dev.bruno.ecommerce.repository;

import dev.bruno.ecommerce.entities.Basket;
import dev.bruno.ecommerce.entities.StatusBasket;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface BasketRepository extends MongoRepository<Basket, String> {

    Optional<Basket> findByClientAndStatus(Long client, StatusBasket status);
}
