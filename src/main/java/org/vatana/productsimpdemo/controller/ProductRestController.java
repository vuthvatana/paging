package org.vatana.productsimpdemo.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.vatana.productsimpdemo.model.dto.ProductRequest;
import org.vatana.productsimpdemo.model.dto.ProductResponse;
import org.vatana.productsimpdemo.model.dto.UpdateProductRequest;
import org.vatana.productsimpdemo.model.service.ProductService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/products")
public class ProductRestController {
    private final ProductService productService;

//    method handler

    @GetMapping
    public List<ProductResponse> getProducts() {
        return productService.findAllProducts();
    }


//    find product by id
    @GetMapping("/{id}")
    public ProductResponse getProductById(@PathVariable int id) {
        return productService.findProductsById(id);
    }

    @PostMapping
    public ProductResponse createProduct(@Valid @RequestBody ProductRequest productRequest) {
        return productService.createProduct(productRequest);
    }

    @PatchMapping("/{id}")
    public ProductResponse updateProduct(@PathVariable int id, @RequestBody UpdateProductRequest updateProductRequest) {
        return productService.updateProduct(id,updateProductRequest);
    }

    @DeleteMapping("/{id}")
    public boolean deleteProduct(@PathVariable int id) {
        return productService.deleteProduct(id);
    }
}
