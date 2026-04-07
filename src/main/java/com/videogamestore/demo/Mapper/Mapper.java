package com.videogamestore.demo.Mapper;


import com.videogamestore.demo.dto.ProductDTO;
import com.videogamestore.demo.model.Product;

public class Mapper {

    public static ProductDTO toProdDto(Product p) {
        if (p == null) return null;
        int qty = p.getAvailableQuantity() != null ? p.getAvailableQuantity() : 0;
        return ProductDTO.builder()
                .id_prod(p.getId_prod())
                .name(p.getName())
                .brand(p.getBrand())
                .cost(p.getCost())
                .availableQuantity(qty)
                .build();
    }
}
