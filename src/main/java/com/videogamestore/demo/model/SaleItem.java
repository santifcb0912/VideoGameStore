package com.videogamestore.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class SaleItem {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    // Cargamos la venta asociada de forma perezosa para que un listado de items
    // no dispare automáticamente la carga de todas las cabeceras de venta.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sale_id")
    private Sale sale;

    // También usamos LAZY aquí para que el detalle de venta no obligue
    // a cargar el catálogo completo de productos asociados.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private Product product;

    private int quantity;

    private Double unitPrice; // Precio del producto en el momento de la venta
}
