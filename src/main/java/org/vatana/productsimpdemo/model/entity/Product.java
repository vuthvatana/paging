package org.vatana.productsimpdemo.model.entity;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Product {
    private int id;
    private String name;
    private String description;
    private Float price;
//    one-to-many table/entity
//    private Category category;
    private int userId; // list of the user that create the product
}
