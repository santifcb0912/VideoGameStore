package com.videogamestore.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long customer_id;
    private String name;
    private String lastName;
    private String national_id;

    // Usamos LAZY para no cargar todas las ventas del cliente en cada consulta.
    // Esto mejora el rendimiento y solo trae la colección cuando realmente se accede a ella.
    @OneToMany(mappedBy = "customer", fetch = FetchType.LAZY)
    private java.util.List<Sale> sales;
}
 