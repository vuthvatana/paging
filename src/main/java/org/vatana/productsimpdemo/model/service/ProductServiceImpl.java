package org.vatana.productsimpdemo.model.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.vatana.productsimpdemo.mapper.ProductMapper;
import org.vatana.productsimpdemo.model.dto.ProductRequest;
import org.vatana.productsimpdemo.model.dto.ProductResponse;
import org.vatana.productsimpdemo.model.dto.UpdateProductRequest;
import org.vatana.productsimpdemo.model.entity.Product;
import org.vatana.productsimpdemo.model.repo.ProductRepo;

import java.util.List;
import java.util.NoSuchElementException;

@Slf4j
@Service
@RequiredArgsConstructor

public class ProductServiceImpl implements ProductService {
//    inject the repository here
    private final ProductRepo productRepo;
    private final ProductMapper productMapper;
    @Override
    public ProductResponse createProduct(ProductRequest  productRequest) {
        // create entity product from the request
        Product product = productMapper.mapToProduct(productRequest);
        productRepo.save(product);
        return productMapper.mapToResponse(product);
    }
    @Override
    public List<ProductResponse> findAllProducts(){
        return productRepo.findAll().stream()
                .map(productMapper::mapToResponse)
                .toList();
    }
    @Override
    public ProductResponse findProductsById(Integer id) {
        var product = productRepo.findById(id)
                        .orElseThrow(() -> new NoSuchElementException("product with id ="+ id +" is not found"));

        return productMapper.mapToResponse(product);
    }
    @Override
    public Page<ProductResponse> findAllProductsPage(Pageable pageable) {
        return productRepo.findAll(pageable)
                .map(productMapper::mapToResponse);
    }

    @Override
    public Page<ProductResponse> findAllProductsPageKeyword(Pageable pageable,String keyword) {
        var product =  productRepo.findByNameContainsIgnoreCase(keyword,pageable);
        return product.map(productMapper::mapToResponse);
    }

    @Override
    public ProductResponse updateProduct(Integer id, UpdateProductRequest updateProductRequest) {
        var existingProduct = productRepo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("product with id ="+ id +" is not found"));

        if(updateProductRequest.name() != null){
            existingProduct.setName(updateProductRequest.name());
        }
        if(updateProductRequest.description() != null){
            existingProduct.setDescription(updateProductRequest.description());
        }
        if(updateProductRequest.price() != null ){
            existingProduct.setPrice(updateProductRequest.price());
        }

        productRepo.save(existingProduct);
        return productMapper.mapToResponse(existingProduct);
    }
    @Override
    public boolean deleteProduct(Integer id) {
        if(productRepo.existsById(id)){
            productRepo.deleteById(id);
            return true;
        }
        return false;
    }
}
