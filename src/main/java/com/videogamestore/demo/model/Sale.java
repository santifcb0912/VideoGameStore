package com.videogamestore.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor

@Entity
public class Sale {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id_sale;
    private LocalDate dateSale;
    private Double price; // Total de la venta (puede calcularse sumando los items)

    // Relación con Customer cargada de forma diferida para evitar joins innecesarios
    // cuando solo necesitamos datos básicos de la venta.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    private Customer customer;

    // Colección marcada como LAZY para no traer todos los items de la venta
    // en cada consulta; se cargan bajo demanda cuando se accede a 'items'.
    @OneToMany(mappedBy = "sale", cascade = CascadeType.ALL, orphanRemoval = true,
            fetch = FetchType.LAZY)
    private List<SaleItem> items;
}
