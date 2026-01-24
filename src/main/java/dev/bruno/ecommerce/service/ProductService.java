package dev.bruno.ecommerce.service;

import dev.bruno.ecommerce.client.PlatzStoreClient;
import dev.bruno.ecommerce.controller.dto.response.PlatzStoreClientResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import java.util.List;

@Slf4j
@Service
public class ProductService {

    private final PlatzStoreClient platzStoreClient;

    public ProductService(PlatzStoreClient platzStoreClient) {
        this.platzStoreClient = platzStoreClient;
    }


    @Cacheable(value = "products")
    public List<PlatzStoreClientResponse> listarProdutos() {
        log.info("Listando todos os produtos");
        return platzStoreClient.listarProdutos();
    }

    @Cacheable(value = "product", key = "#productId")
    public PlatzStoreClientResponse buscarProdutosPorId(Long productId) {
        log.info("Buscando produto de ID {}", productId);
        return platzStoreClient.buscarProdutosPorId(productId);
    }
}
