package org.vatana.productsimpdemo.model.entity;

import lombok.*;

import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Category {
    private Integer id;
    private String name;
    private String description;
    private LocalDateTime creationDate;
    private Boolean status;
}
