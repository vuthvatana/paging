package org.vatana.productsimpdemo.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.*;
import org.vatana.productsimpdemo.model.dto.ProductRequest;
import org.vatana.productsimpdemo.model.dto.ProductResponse;
import org.vatana.productsimpdemo.model.dto.UpdateProductRequest;
import org.vatana.productsimpdemo.model.service.CategoryService;
import org.vatana.productsimpdemo.model.service.ProductService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/products")
public class ProductRestController {
    private final ProductService productService;
    private final CategoryService categoryService;

    //    method handler
//    @GetMapping
//    public List<ProductResponse> getProducts() {
//        return productService.findAllProducts();
//    }

    @GetMapping
    public Page<ProductResponse> findAllProductsPage(
            @RequestParam(required = false, defaultValue = "") String keyword,
            Pageable pageable
    ) {
        return productService.findAllProductsPageKeyword(pageable, keyword);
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
