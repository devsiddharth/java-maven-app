package com.java.maven.model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Product {
    private int id;
    private String name;
    private double price;
    private String category;
    private StockAvailability stockAvailability;

}
