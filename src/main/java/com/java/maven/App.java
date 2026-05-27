package com.java.maven;

import com.java.maven.model.Product;
import com.java.maven.model.StockAvailability;

import java.util.ArrayList;
import java.util.List;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {

        Product product = Product.builder()
                .id(1)
                .name("Book")
                .price(35.00)
                .category("Stationary")
                .stockAvailability(StockAvailability.AVAILABILE)
                .build();

        Product product2 = Product.builder()
                .id(2)
                .name("Pen")
                .price(10.00)
                .category("Stationary")
                .stockAvailability(StockAvailability.OUTOFSTOCK)
                .build();

        System.out.println("Hello World!");

        List<Product> products = new ArrayList<>();
        products.add(product);
        products.add(product2);

        System.out.println(products.get(0).getName());
    }
}
