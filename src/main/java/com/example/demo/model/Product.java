package com.example.demo.model;

import lombok.Data;

@Data
public class Product {
    private String id;
    private String name;
    private Double price;
    private String category;
    private Integer stock;
}
