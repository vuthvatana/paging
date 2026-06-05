package org.vatana.productsimpdemo.model.repo;


import org.springframework.stereotype.Repository;
import org.vatana.productsimpdemo.model.entity.Category;
import org.vatana.productsimpdemo.model.entity.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Repository
public class ProductRepo {
    private static List<Product> products = new ArrayList<>(){{
        add(new Product(1001,"coca cola", "the best will always be compared with.", 0.5f,1));
        add(new Product(1002,"pepsi", "better than coca cola.", 0.5f, 1));
        add(new Product(1003,"fanta", "Best For family reunion couple with coca and pepsi.", 0.5f,3));
        add(new Product(1004,"hanuman", "Give us a sweet violence.", 0.5f,5));
        add(new Product(1005,"sting", "Unlimited Diabetes.", 0.5f,2));
    }};

    public List<Product> getProductsList() {
        return products;
    }


    public Product createProduct(Product product) {
        products.add(product);
        return product;
    }

//    Optional<Product>...
    public Product findProductById(int id) {
        return products.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("NO PRODUCT FOUND WITH ID " + id));
    }

    public boolean deleteProduct(Integer id) {
        return products.removeIf(p -> p.getId() == id);
    }

    public Product updateProduct(Product updateProduct) {
        for(int i= 0 ; i < products.size(); i++){
            var product = products.get(i);
            if(product.getId() == updateProduct.getId()){
//                product.setId(updateProduct.getId());
                products.set(i , updateProduct);
                return updateProduct;
            }
        }
        return null;
    }
}
