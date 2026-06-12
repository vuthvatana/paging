package org.vatana.productsimpdemo.model.repo;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.vatana.productsimpdemo.model.entity.Product;

@Repository
public interface ProductRepo extends JpaRepository<Product,Integer> {
    Page<Product> findByNameContainsIgnoreCase(String name, Pageable pageable);
}
