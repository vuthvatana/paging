package org.vatana.productsimpdemo.model.repo;

import org.springframework.stereotype.Repository;
import org.vatana.productsimpdemo.model.entity.Category;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Repository
public class CategoryRepo {
    private static List<Category> categories = new ArrayList<>(){{
        add(new Category(1,"Furniture","", LocalDateTime.now(),true));
        add(new Category(2,"Bath","", LocalDateTime.now(),false));
        add(new Category(3,"Skincare","", LocalDateTime.now(),true));
        add(new Category(4,"Furniture","", LocalDateTime.now(),false));
    }};

    public List<Category> getAllCategoryList() {
        return categories;
    }

    public Category getCategoryById(int id) {
        return categories.stream()
                .filter(category -> category.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Category createCategory(Category category) {
       categories.add(category);
       return category;
    }

    public Category updateCategory(Category updateCategory) {
        for(int i = 0 ; i < categories.size(); i++){
            var  category = categories.get(i);
            if(category.getId() == updateCategory.getId()){
                categories.set(i, updateCategory);
                return updateCategory;
            }
        }
        return null;
    }

    public boolean deleteCategoryById(int id) {
        return categories.removeIf(category -> category.getId().equals(id));
    }


}
