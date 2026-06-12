package org.vatana.productsimpdemo.model.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.vatana.productsimpdemo.model.dto.ProductRequest;
import org.vatana.productsimpdemo.model.dto.ProductResponse;
import org.vatana.productsimpdemo.model.dto.UpdateProductRequest;
import org.vatana.productsimpdemo.model.entity.Product;

import java.util.List;

@Service

//for the loosely coupling design
//this interface will be implemented by other class

public interface ProductService {
    ProductResponse createProduct(ProductRequest productRequest);
    List<ProductResponse> findAllProducts();
    ProductResponse findProductsById(Integer id);
//    page for pagination
    Page<ProductResponse> findAllProductsPage(Pageable pageable);
    Page<ProductResponse> findAllProductsPageKeyword(Pageable pageable, String keyword);
    ProductResponse updateProduct(Integer id, UpdateProductRequest updateProductRequest);
    boolean deleteProduct(Integer id);
}
