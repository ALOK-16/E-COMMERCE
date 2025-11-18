package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Product
{
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private int id;
 private String name;
 private String descp;
 private String brand;
 private BigDecimal price;
 private String category;
 @JsonFormat(pattern = "dd-MM-yyyy")
 private LocalDate releaseDate;
 private boolean available;
 private int quantity;
 private String imageName;
 private String imageType;
 @Lob
 private byte[] imageData;

}
