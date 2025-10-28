package com.example.reactive_demo.controller;

import com.example.reactive_demo.model.Product;
import com.example.reactive_demo.service.ProductService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

// ✅ Added imports
import org.springframework.http.MediaType;
import java.time.Duration;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // ✅ Get all products
    @GetMapping
    public Flux<Product> getAllProducts() {
        return service.getAllProducts();
    }

    // ✅ Get product by ID
    @GetMapping("/{id}")
    public Mono<Product> getProductById(@PathVariable String id) {
        return service.getProductById(id);
    }

    // ✅ NEW → Streaming Endpoint (SSE) with delay
    @GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<Product> streamProducts() {
        return service.getAllProducts().delayElements(Duration.ofSeconds(2));
    }
}
