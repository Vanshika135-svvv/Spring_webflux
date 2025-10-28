package com.example.reactive_demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// ✅ Add these imports
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor

// ✅ Mark this class as MongoDB document
@Document(collection = "products")
public class Product {

    @Id
    private String id;
    private String name;
    private double price;
}
