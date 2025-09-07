package com.example.hexagonal.infrastructure.adapter.in.web;

import com.example.hexagonal.application.port.in.CreateProductCommand;
import com.example.hexagonal.application.port.in.ProductServicePort;
import com.example.hexagonal.application.port.in.UpdateProductCommand;
import com.example.hexagonal.domain.model.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/products")
public class ProductController {
    private final ProductServicePort productService;

    public ProductController(ProductServicePort productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody CreateProductCommand command) {
        Product product = productService.createProduct(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(product);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable Long id) {
        Product product = productService.getProductById(id);
        return ResponseEntity.ok(product);
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        return ResponseEntity.ok(products);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id,
                                                 @RequestBody UpdateProductCommand command) {
        Product product = productService.updateProduct(id, command);
        return ResponseEntity.ok(product);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchProducts(@RequestParam String name) {
        List<Product> products = productService.searchProducts(name);
        return ResponseEntity.ok(products);
    }

    @PostMapping("/{id}/purchase")
    public ResponseEntity<Product> purchaseProduct(@PathVariable Long id,
                                                   @RequestParam Integer quantity) {
        Product product = productService.purchaseProduct(id, quantity);
        return ResponseEntity.ok(product);
    }
}
