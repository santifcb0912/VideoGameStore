package com.videogamestore.demo.model;

import jakarta.persistence.*;
import java.util.List;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter @Setter
@Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id_prod;
    private String name;
    private String brand;
    private Double cost;
    private Integer availableQuantity; // Integer permite null si el JSON omite el campo
    // La colección de SaleItem se carga en modo LAZY para evitar traer
    // todas las ventas donde aparece este producto en cada consulta al catálogo.
    @OneToMany(mappedBy = "product", fetch = FetchType.LAZY)
    private List<SaleItem> saleItems;
    //campo borrado logico
    @Column (nullable = false)
    private boolean active = true;


}
