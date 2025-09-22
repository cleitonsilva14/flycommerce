package br.com.flycommerce.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "tb_product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", length = 80)
    private String name;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "brand", length = 80)
    private String brand;

    @Column(name = "price", scale = 2, precision = 10)
    private BigDecimal price;

    @Column(name = "category", length = 80)
    private String category;

    @Column(name = "release")
    private LocalDate releaseDate = LocalDate.now();

    @Column(name = "available")
    private Boolean available;

    @Column(name = "quantity")
    private int quantity;

    private String imageName;
    private String imageType;


    @Lob
    private byte[] imageData;


}
