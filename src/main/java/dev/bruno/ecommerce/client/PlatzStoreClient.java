package dev.bruno.ecommerce.client;

import dev.bruno.ecommerce.controller.dto.response.PlatzStoreClientResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;

@FeignClient(name = "PlatzStoreClient", url = "https://api.escuelajs.co/api/v1")
public interface PlatzStoreClient {

    @GetMapping("/products")
    List<PlatzStoreClientResponse> listarProdutos();

    @GetMapping("/products/{id}")
    PlatzStoreClientResponse buscarProdutosPorId(@PathVariable Long id);
}
