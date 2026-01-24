package dev.bruno.ecommerce.controller;

import dev.bruno.ecommerce.controller.dto.response.PlatzStoreClientResponse;
import dev.bruno.ecommerce.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;


@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService produtoService;

    public ProductController(ProductService produtoService) {
        this.produtoService = produtoService;
    }


    @GetMapping
    public ResponseEntity<List<PlatzStoreClientResponse>> listarProdutos() {

        return ResponseEntity.ok().body(produtoService.listarProdutos());

    }

    @GetMapping("/{id}")
    public ResponseEntity<PlatzStoreClientResponse> buscarProdutoPorId(@PathVariable Long id) {

        return ResponseEntity.ok().body(produtoService.buscarProdutosPorId(id));
    }
}
