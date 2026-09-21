package com.projects.Ecomm.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Data
@NoArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id ;
//    private String brand;
    private String name;
    private String description;
    private float price;
    private String category;
    private Date releasedate;
    private boolean availability;
    private int quantity;
    private  String imageName;
    private String imageType;
    @Lob
    private byte[] imageData;
}
