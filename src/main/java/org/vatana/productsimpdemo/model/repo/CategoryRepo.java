package org.vatana.productsimpdemo.model.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.vatana.productsimpdemo.model.dto.CategoryResponse;
import org.vatana.productsimpdemo.model.entity.Category;

import java.util.List;

public interface CategoryRepo extends JpaRepository<Category,Integer> {
    boolean existsByName(String name);
//    List<Category> findByName(String name);
}
