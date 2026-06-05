package org.vatana.productsimpdemo.model.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.Mapping;
import org.vatana.productsimpdemo.model.dto.ProductRequest;
import org.vatana.productsimpdemo.model.dto.ProductResponse;
import org.vatana.productsimpdemo.model.dto.UpdateProductRequest;
import org.vatana.productsimpdemo.model.entity.Product;
import org.vatana.productsimpdemo.model.repo.ProductRepo;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor

public class ProductServiceImpl implements ProductService {
//    inject the repository here
    private final ProductRepo productRepo;
    private Integer nextId = 1006;

    private Product mapToEntity(ProductRequest productRequest) {
        Product product = new Product();
        product.setName(productRequest.name());
        product.setDescription(productRequest.description());
        product.setPrice(productRequest.price());

        return product;
    }

    private ProductResponse mapToResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice()
        );
    }

    @Override
    public ProductResponse createProduct(ProductRequest  productRequest) {
//        create entity product from the request
        var product = mapToEntity(productRequest);
//        set static userId
        product.setUserId(1);
        product.setId(nextId++);

        return mapToResponse(productRepo.createProduct(product));
    }

    @Override
    public List<ProductResponse> findAllProducts(){
        var productList = productRepo.getProductsList()
                                    .stream()
                                    .map(response -> new ProductResponse(
                                            response.getId(),
                                            response.getName(),
                                            response.getDescription(),
                                            response.getPrice()
                                    ))
                                    .toList();

        var productList1 = productRepo.getProductsList()
                                    .stream()
                                    .map(this::mapToResponse)
                                    .toList();
        return productList1;
    }

    @Override
    public ProductResponse findProductsById(Integer id) {
        var product =  productRepo.findProductById(id);

        if(product == null){
            log.info("Product with id {} is not found", id);
            return null;
        }
        return mapToResponse(product);
    }

    @Override
    public ProductResponse updateProduct(Integer id, UpdateProductRequest updateProductRequest) {

        var existingProduct = productRepo.findProductById(id);

        if(existingProduct == null){
            log.info("Product with id {} is not found", id);
            return null;
        }

        if(updateProductRequest.name() != null){
            existingProduct.setName(updateProductRequest.name());
        }
        if(updateProductRequest.description() != null){
            existingProduct.setDescription(updateProductRequest.description());
        }
        if(updateProductRequest.price() != null ){
            existingProduct.setPrice(updateProductRequest.price());
        }

        productRepo.updateProduct(existingProduct);

        return mapToResponse(existingProduct);
    }

    @Override
    public boolean deleteProduct(Integer id) {
        return productRepo.deleteProduct(id);
    }
}
