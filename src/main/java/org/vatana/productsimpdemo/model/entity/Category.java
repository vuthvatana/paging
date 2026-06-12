package org.vatana.productsimpdemo.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString

@Entity(name = "category_tbl")
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String description;
    private LocalDateTime creationDate;
    private Boolean isDeleted = Boolean.FALSE;

    // one category can have many products
    @OneToMany(mappedBy = "category")
    private List<Product> product;

}
