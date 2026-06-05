package org.vatana.productsimpdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class ProductSimpDemoApplication {

    public static void main(String[] args) {
       ApplicationContext applicationContext = SpringApplication.run(ProductSimpDemoApplication.class, args);
    }

}
